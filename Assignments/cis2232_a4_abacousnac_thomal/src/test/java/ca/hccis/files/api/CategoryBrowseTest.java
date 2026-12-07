package ca.hccis.files.api;

import java.util.List;
import java.util.Scanner;

public class CategoryBrowseTest {
    public static void main(String[] args) {
        MealApiService apiService = new MealApiService();
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("================================");
            System.out.println("        RECIPE CATEGORIES");
            System.out.println("================================");

            // Retrieve all categories
            List<MealCategory> categories =
                    apiService.getCategories();

            if (categories == null || categories.isEmpty()) {
                System.out.println("No categories available.");
                return;
            }

            // Display available categories
            System.out.println("\nAVAILABLE CATEGORIES:\n");

            for (int i = 0; i < categories.size(); i++) {
                MealCategory category = categories.get(i);
                System.out.println((i + 1) + ". "
                        + category.getStrCategory());
            }

            // Ask the user to select a category
            System.out.print("\nSelect a category number: ");
            String selection = input.nextLine().trim();
            int categoryNumber;
            try {
                categoryNumber = Integer.parseInt(selection);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                return;
            }

            // Validate the selection
            if (categoryNumber < 1
                    || categoryNumber > categories.size()) {
                System.out.println("Invalid category selection.");
                return;
            }

            // Retrieve the selected category
            MealCategory selectedCategory =
                    categories.get(categoryNumber - 1);

            System.out.println("\nSelected category: "
                    + selectedCategory.getStrCategory());

            System.out.println("\nDescription:");
            System.out.println(
                    selectedCategory.getStrCategoryDescription()
            );

            System.out.println("\nRetrieving meals...");

            // Retrieve meals belonging to the category
            MealResponse response =
                    apiService.getMealsByCategory(
                            selectedCategory.getStrCategory()
                    );

            List<Meal> meals = response.getMeals();

            // Display matching meals
            if (meals == null || meals.isEmpty()) {
                System.out.println("No meals found.");
            } else {
                System.out.println("\n================================");
                System.out.println("          MEALS FOUND");
                System.out.println("================================");

                System.out.println("Number of meals: "
                        + meals.size());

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
                    "An error occurred while browsing categories."
            );
            System.out.println(e.getMessage());
        }
    }
}

