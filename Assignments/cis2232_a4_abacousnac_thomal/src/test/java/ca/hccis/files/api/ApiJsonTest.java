package ca.hccis.files.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ApiJsonTest {
    public static void main(String[] args) {
        MealApiService apiService = new MealApiService();
        try {
            System.out.println("Retrieving meal information...");

            // Retrieve the JSON response from TheMealDB
            String jsonResponse = apiService.getJsonResponse(
                    "search.php?s=Arrabiata"
            );

            // Parse the JSON string into a JSON element
            JsonElement rootElement = JsonParser.parseString(jsonResponse);

            // Check that the response is a JSON object
            if (!rootElement.isJsonObject()) {
                System.out.println("Invalid JSON response.");
                return;
            }

            // Get the root JSON object
            JsonObject rootObject = rootElement.getAsJsonObject();

            // Retrieve the meals array
            JsonElement mealsElement = rootObject.get("meals");

            // Check whether meals were returned
            if (mealsElement == null || mealsElement.isJsonNull()) {
                System.out.println("No meals found.");
                return;
            }

            JsonArray mealsArray = mealsElement.getAsJsonArray();

            System.out.println("JSON processing successful!");
            System.out.println("Number of meals found: "
                    + mealsArray.size());

            // Loop through the returned meals
            for (JsonElement mealElement : mealsArray) {

                JsonObject mealObject = mealElement.getAsJsonObject();

                System.out.println("\n----------------------------");
                System.out.println("MEAL INFORMATION");
                System.out.println("----------------------------");

                System.out.println("Meal ID: "
                        + getValue(mealObject, "idMeal"));

                System.out.println("Meal Name: "
                        + getValue(mealObject, "strMeal"));

                System.out.println("Category: "
                        + getValue(mealObject, "strCategory"));

                System.out.println("Cuisine: "
                        + getValue(mealObject, "strArea"));

            }

        } catch (Exception e) {

            System.out.println("Error processing API response.");
            System.out.println(e.getMessage());

        }
    }

    /**
     * Safely retrieves a value from a JSON object.
     *
     * @param object the JSON object
     * @param key the field name
     * @return the field value or N/A if unavailable
     */
    private static String getValue(JsonObject object, String key) {
        JsonElement element = object.get(key);
        if (element == null || element.isJsonNull()) {
            return "N/A";
        }
        return element.getAsString();
    }
}
