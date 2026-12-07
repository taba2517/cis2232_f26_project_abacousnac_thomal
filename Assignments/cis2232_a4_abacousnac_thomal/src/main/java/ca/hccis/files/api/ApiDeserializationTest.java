package ca.hccis.files.api;

import com.google.gson.Gson;

public class ApiDeserializationTest {
    public static void main(String[] args) {
        MealApiService apiService = new MealApiService();
        try {
            System.out.println("Retrieving meal information...");

            // Retrieve JSON from the API
            String jsonResponse = apiService.getJsonResponse(
                    "search.php?s=Arrabiata"
            );

            // Create Gson instance
            Gson gson = new Gson();

            // Convert JSON into Java objects
            MealResponse mealResponse = gson.fromJson(
                    jsonResponse,
                    MealResponse.class
            );

            // Display the retrieved meals
            if (mealResponse.getMeals() != null) {
                System.out.println("\nDeserialization successful!");
                System.out.println("Number of meals found: "
                        + mealResponse.getMeals().size());

                for (Meal meal : mealResponse.getMeals()) {

                    System.out.println("\n----------------------------");
                    System.out.println("MEAL INFORMATION");
                    System.out.println("----------------------------");

                    System.out.println("Meal ID: "
                            + meal.getIdMeal());

                    System.out.println("Meal Name: "
                            + meal.getStrMeal());

                    System.out.println("Category: "
                            + meal.getStrCategory());

                    System.out.println("Cuisine: "
                            + meal.getStrArea());
                }
            } else {
                System.out.println("No meals found.");
            }
        } catch (Exception e) {
            System.out.println("Error processing API response.");
            System.out.println(e.getMessage());
        }
    }
}
