package ca.hccis.files.api;

import java.util.List;
import java.util.Scanner;

public class MealDetailsTest {
    public static void main(String[] args) {
        MealApiService apiService = new MealApiService();
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("================================");
            System.out.println("       COMPLETE RECIPE DETAILS");
            System.out.println("================================");

            System.out.print("\nEnter a meal ID: ");

            String mealId = input.nextLine().trim();

            if (mealId.isEmpty()) {
                System.out.println("Please enter a meal ID.");
                return;
            }

            System.out.println("\nRetrieving recipe...");
            System.out.println("Please wait...\n");

            // Retrieve the complete recipe
            Meal meal = apiService.getMealById(mealId);

            if (meal == null) {
                System.out.println("No recipe found with ID: " + mealId);
                return;
            }

            // Display basic meal information
            System.out.println("================================");
            System.out.println("         RECIPE INFORMATION");
            System.out.println("================================");

            System.out.println("Meal ID: " + meal.getIdMeal());
            System.out.println("Meal Name: " + meal.getStrMeal());
            System.out.println("Category: " + meal.getStrCategory());
            System.out.println("Cuisine: " + meal.getStrArea());

            // Display ingredients and measurements
            System.out.println("\n================================");
            System.out.println("           INGREDIENTS");
            System.out.println("================================");

            List<String> ingredients = meal.getIngredientDetails();

            if (ingredients.isEmpty()) {
                System.out.println("No ingredients available.");
            } else {
                int count = 1;
                for (String ingredient : ingredients) {

                    System.out.println(count + ". " + ingredient);
                    count++;
                }
            }

            // Display cooking instructions
            System.out.println("\n================================");
            System.out.println("       COOKING INSTRUCTIONS");
            System.out.println("================================");

            String instructions = meal.getStrInstructions();

            if (instructions == null || instructions.trim().isEmpty()) {
                System.out.println("No instructions available.");
            } else {

                System.out.println(instructions);
            }

            // Display image and video information
            System.out.println("\n================================");
            System.out.println("         MEDIA INFORMATION");
            System.out.println("================================");

            System.out.println("Image URL: "
                    + (meal.getStrMealThumb() == null
                    ? "N/A" : meal.getStrMealThumb()));

            System.out.println("YouTube URL: "
                    + (meal.getStrYoutube() == null
                    ? "N/A" : meal.getStrYoutube()));

            System.out.println("\nRecipe retrieved successfully!");
        } catch (Exception e) {
            System.out.println("An error occurred while retrieving the recipe.");
            System.out.println(e.getMessage());
        }
    }
}
