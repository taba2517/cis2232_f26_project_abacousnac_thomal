package ca.hccis.files.api;

import java.util.List;
import java.util.Scanner;

public class IngredientSearchTest {
    public static void main(String[] args) {
        MealApiService apiService = new MealApiService();
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("================================");
            System.out.println("      INGREDIENT SEARCH");
            System.out.println("================================");

            System.out.print("\nEnter an ingredient: ");

            String ingredient = input.nextLine().trim();

            // Validate the input
            if (ingredient.isEmpty()) {
                System.out.println("Please enter an ingredient.");
                return;
            }

            System.out.println("\nSearching for meals containing: "
                    + ingredient);

            System.out.println("Please wait...\n");

            // Retrieve matching meals
            MealResponse response =
                    apiService.getMealsByIngredient(ingredient);

            List<Meal> meals = response.getMeals();

            // Check whether matching meals were found
            if (meals == null || meals.isEmpty()) {
                System.out.println(
                        "No meals found containing: " + ingredient
                );
            } else {
                System.out.println("Search successful!");

                System.out.println("Number of meals found: "
                        + meals.size());

                System.out.println("\n================================");
                System.out.println("         SEARCH RESULTS");
                System.out.println("================================");

                int count = 1;
                for (Meal meal : meals) {
                    System.out.println("\nMeal #" + count);

                    System.out.println("Meal ID: "
                            + meal.getIdMeal());

                    System.out.println("Meal Name: "
                            + meal.getStrMeal());

                    System.out.println("Image URL: "
                            + meal.getStrMealThumb());

                    System.out.println("--------------------------------");

                    count++;
                }
            }
        } catch (Exception e) {
            System.out.println(
                    "An error occurred during ingredient search."
            );
            System.out.println(e.getMessage());
        }
    }
}
