package ca.hccis.files.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import com.google.gson.Gson;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class MealApiService {
    // The base URL of TheMealDB API
    private static final String BASE_URL =
            "https://www.themealdb.com/api/json/v1/1/";

    // HTTP client used to communicate with the API
    private final HttpClient httpClient;

    /**
     * Constructor initializes the HTTP client.
     */
    public MealApiService() {
        httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    /**
     * Sends an HTTP GET request to TheMealDB API.
     *
     * @param endpoint the API endpoint to access
     * @return the JSON response received from the API
     */
    public String getJsonResponse(String endpoint)
            throws IOException, InterruptedException {
        // Build the complete API URL
        URI uri = URI.create(BASE_URL + endpoint);

        // Create the HTTP GET request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .timeout(Duration.ofSeconds(15))
                .GET()
                .build();

        // Send the request and receive the response
        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        // Check the HTTP response status
        if (response.statusCode() != 200) {
            throw new IOException(
                    "API request failed. HTTP Status: "
                            + response.statusCode()
            );
        }

        // Return the JSON response
        return response.body();
    }

    /**
     * Searches for meals using their name.
     *
     * @param mealName the name or keyword to search for
     * @return a MealResponse containing matching meals
     */
    public MealResponse searchMealsByName(String mealName)
            throws IOException, InterruptedException {
        // Encode the search term for use in a URL
        String encodedName = URLEncoder.encode(
                mealName,
                StandardCharsets.UTF_8
        );

        // Retrieve the JSON response
        String jsonResponse = getJsonResponse(
                "search.php?s=" + encodedName
        );

        // Convert JSON into a MealResponse object
        Gson gson = new Gson();

        return gson.fromJson(jsonResponse, MealResponse.class);
    }

    /**
     * Retrieves a random meal from TheMealDB.
     *
     * @return a randomly selected Meal object
     */
    public Meal getRandomMeal()
            throws IOException, InterruptedException {
        // Retrieve a random meal from the API
        String jsonResponse = getJsonResponse("random.php");

        // Convert JSON into a MealResponse object
        Gson gson = new Gson();

        MealResponse response = gson.fromJson(
                jsonResponse,
                MealResponse.class
        );

        // Retrieve the first meal from the response
        if (response.getMeals() != null
                && !response.getMeals().isEmpty()) {

            return response.getMeals().get(0);
        }

        return null;
    }

    /**
     * Retrieves all available meal categories.
     *
     * @return a list of meal categories
     */
    public List<MealCategory> getCategories()
            throws IOException, InterruptedException {
        // Retrieve the categories JSON response
        String jsonResponse = getJsonResponse("categories.php");

        // Convert JSON into Java objects
        Gson gson = new Gson();

        CategoryResponse response = gson.fromJson(
                jsonResponse,
                CategoryResponse.class
        );

        return response.getCategories();
    }


    /**
     * Retrieves meals belonging to a selected category.
     *
     * @param category the category to search for
     * @return a MealResponse containing matching meals
     */
    public MealResponse getMealsByCategory(String category)
            throws IOException, InterruptedException {
        // Encode the category name
        String encodedCategory = URLEncoder.encode(
                category,
                StandardCharsets.UTF_8
        );

        // Retrieve meals belonging to the category
        String jsonResponse = getJsonResponse(
                "filter.php?c=" + encodedCategory
        );

        // Convert JSON into Java objects
        Gson gson = new Gson();

        return gson.fromJson(jsonResponse, MealResponse.class);
    }

    /**
     * Retrieves meals containing a specific ingredient.
     *
     * @param ingredient the ingredient to search for
     * @return a MealResponse containing matching meals
     */
    public MealResponse getMealsByIngredient(String ingredient)
            throws IOException, InterruptedException {
        // Convert the ingredient into the expected URL format
        String formattedIngredient = ingredient.trim()
                .replace(" ", "_");

        // Encode the ingredient for use in the URL
        String encodedIngredient = URLEncoder.encode(
                formattedIngredient,
                StandardCharsets.UTF_8
        );

        // Retrieve meals containing the ingredient
        String jsonResponse = getJsonResponse(
                "filter.php?i=" + encodedIngredient
        );

        // Convert JSON into Java objects
        Gson gson = new Gson();

        return gson.fromJson(jsonResponse, MealResponse.class);
    }

    /**
     * Retrieves the complete details of a meal using its ID.
     *
     * @param mealId the unique ID of the meal
     * @return the complete Meal object
     */
    public Meal getMealById(String mealId)
            throws IOException, InterruptedException {
        // Validate the meal ID
        if (mealId == null || !mealId.trim().matches("\\d+")) {
            throw new IllegalArgumentException(
                    "Please provide a valid numeric meal ID."
            );
        }

        // Encode the meal ID
        String encodedId = URLEncoder.encode(
                mealId.trim(),
                StandardCharsets.UTF_8
        );

        // Retrieve the complete meal JSON response
        String jsonResponse = getJsonResponse(
                "lookup.php?i=" + encodedId
        );

        // Convert JSON into Java objects
        Gson gson = new Gson();

        MealResponse response = gson.fromJson(
                jsonResponse,
                MealResponse.class
        );

        // Return the complete meal
        if (response.getMeals() != null
                && !response.getMeals().isEmpty()) {
            return response.getMeals().get(0);
        }
        return null;
    }

}
