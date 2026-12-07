package ca.hccis.files.api;

import java.util.List;
import java.util.Scanner;

public class MealSearchTest {
    public static void main(String[] args) {
        MealApiService apiService = new MealApiService();
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("================================");
            System.out.println("       RECIPE SEARCH");
            System.out.println("================================");

            System.out.print("Enter a meal name to search: ");

            String searchTerm = input.nextLine().trim();

            // Validate the search input
            if (searchTerm.isEmpty()) {
                System.out.println("Please enter a search term.");
                return;
            }

            System.out.println("\nSearching for: " + searchTerm);
            System.out.println("Please wait...\n");

            // Search for meals using the API
            MealResponse response =
                    apiService.searchMealsByName(searchTerm);

            // Retrieve the matching meals
            List<Meal> meals = response.getMeals();

            // Check whether any meals were found
            if (meals == null || meals.isEmpty()) {
                System.out.println("No meals found for: " + searchTerm);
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

                    System.out.println("Category: "
                            + meal.getStrCategory());

                    System.out.println("Cuisine: "
                            + meal.getStrArea());

                    System.out.println("--------------------------------");

                    count++;
                }
            }
        } catch (Exception e) {
            System.out.println("An error occurred while searching.");
            System.out.println(e.getMessage());
        }
    }
}
