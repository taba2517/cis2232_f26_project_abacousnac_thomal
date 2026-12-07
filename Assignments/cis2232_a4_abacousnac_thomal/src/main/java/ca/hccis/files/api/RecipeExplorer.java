package ca.hccis.files.api;

import ca.hccis.util.CisUtility;
import javax.swing.JOptionPane;
import java.util.List;

import java.net.UnknownHostException;
import java.net.ConnectException;
import java.net.http.HttpTimeoutException;

public class RecipeExplorer {
    private static final MealApiService apiService =
            new MealApiService();

    /**
     * Displays the Recipe Explorer console menu.
     */
    public static void runConsole() {
        String option;
        do {
            System.out.println("\n================================");
            System.out.println("         RECIPE EXPLORER");
            System.out.println("================================");

            System.out.println("1) Search meals by name");
            System.out.println("2) Random recipe");
            System.out.println("3) Browse categories");
            System.out.println("4) Search by ingredient");
            System.out.println("5) View complete recipe details");
            System.out.println("X) Return to main menu");

            option = CisUtility.getInputString(
                    "Select an option"
            );

            try {
                switch (option.toUpperCase()) {
                    case "1":
                        searchMealsConsole();
                        break;

                    case "2":
                        randomMealConsole();
                        break;

                    case "3":
                        browseCategoriesConsole();
                        break;

                    case "4":
                        searchIngredientConsole();
                        break;

                    case "5":
                        viewMealDetailsConsole();
                        break;

                    case "X":
                        System.out.println(
                                "Returning to main menu..."
                        );
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println(
                        "Unable to complete the requested operation."
                );
                System.out.println(e.getMessage());
            }
        } while (!option.equalsIgnoreCase("X"));
    }

    /**
     * Displays the Recipe Explorer graphical menu.
     */
    public static void runJOptionPane() {
        boolean running = true;
        while (running) {
            String option = (String) JOptionPane.showInputDialog(
                    null,
                    "Select a Recipe Explorer option:",
                    "Recipe Explorer",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    new String[]{
                            "1) Search meals by name",
                            "2) Random recipe",
                            "3) Browse categories",
                            "4) Search by ingredient",
                            "5) View complete recipe details",
                            "X) Return to main menu"
                    },
                    "1) Search meals by name"
            );

            if (option == null || option.startsWith("X")) {
                running = false;
                continue;
            }

            try {
                switch (option.substring(0, 1)) {
                    case "1":
                        searchMealsJOptionPane();
                        break;

                    case "2":
                        randomMealJOptionPane();
                        break;

                    case "3":
                        browseCategoriesJOptionPane();
                        break;

                    case "4":
                        searchIngredientJOptionPane();
                        break;

                    case "5":
                        viewMealDetailsJOptionPane();
                        break;

                    default:
                        JOptionPane.showMessageDialog(
                                null,
                                "Invalid option."
                        );
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Unable to complete the requested operation.\n"
                                + e.getMessage(),
                        "API Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // Feature methods will be implemented next.
    private static void searchMealsConsole() {
        String searchTerm = CisUtility.getInputString(
                "Enter a meal name to search"
        );

        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            System.out.println("Please enter a meal name.");
            return;
        }

        try {
            MealResponse response =
                    apiService.searchMealsByName(searchTerm);
            List<Meal> meals = response.getMeals();
            if (meals == null || meals.isEmpty()) {
                System.out.println("No meals found.");
                return;
            }

            System.out.println("\n========== SEARCH RESULTS ==========");
            System.out.println("Meals found: " + meals.size());

            for (Meal meal : meals) {
                displayMealSummary(meal);
            }

        } catch (Exception e) {
            System.out.println(
                    getFriendlyErrorMessage(e)
            );
        }
    }

    private static void randomMealConsole() {
        try {
            System.out.println("\nRetrieving a random recipe...");

            Meal meal = apiService.getRandomMeal();

            if (meal == null) {
                System.out.println("No recipe was returned.");
                return;
            }
            displayMealDetails(meal);

        } catch (Exception e) {
            System.out.println(
                    getFriendlyErrorMessage(e)
            );
        }
    }

    private static void browseCategoriesConsole() {
        try {
            List<MealCategory> categories =
                    apiService.getCategories();

            if (categories == null || categories.isEmpty()) {
                System.out.println("No categories available.");
                return;
            }

            System.out.println("\n========== MEAL CATEGORIES ==========");

            for (int i = 0; i < categories.size(); i++) {
                System.out.println((i + 1) + ". "
                        + categories.get(i).getStrCategory());
            }

            String selection = CisUtility.getInputString(
                    "\nSelect a category number"
            );

            int categoryNumber;

            try {
                categoryNumber = Integer.parseInt(selection);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                return;
            }

            if (categoryNumber < 1
                    || categoryNumber > categories.size()) {
                System.out.println("Invalid category selection.");
                return;
            }

            MealCategory selectedCategory =
                    categories.get(categoryNumber - 1);

            System.out.println("\nCategory: "
                    + selectedCategory.getStrCategory());

            System.out.println("\nDescription:");
            System.out.println(
                    selectedCategory.getStrCategoryDescription()
            );

            MealResponse response =
                    apiService.getMealsByCategory(
                            selectedCategory.getStrCategory()
                    );

            List<Meal> meals = response.getMeals();

            if (meals == null || meals.isEmpty()) {
                System.out.println("No meals found in this category.");
                return;
            }

            System.out.println("\nMeals found: " + meals.size());

            for (Meal meal : meals) {
                displayMealSummary(meal);
            }
        } catch (Exception e) {
            System.out.println(
                    getFriendlyErrorMessage(e)
            );
        }
    }

    private static void searchIngredientConsole() {
        String ingredient = CisUtility.getInputString(
                "Enter an ingredient"
        );

        if (ingredient == null || ingredient.trim().isEmpty()) {
            System.out.println("Please enter an ingredient.");
            return;
        }

        try {
            MealResponse response =
                    apiService.getMealsByIngredient(ingredient);

            List<Meal> meals = response.getMeals();

            if (meals == null || meals.isEmpty()) {
                System.out.println(
                        "No meals found containing " + ingredient
                );
                return;
            }

            System.out.println("\n========== INGREDIENT RESULTS ==========");
            System.out.println("Ingredient: " + ingredient);
            System.out.println("Meals found: " + meals.size());

            for (Meal meal : meals) {
                displayMealSummary(meal);
            }

        } catch (Exception e) {
            System.out.println(
                    getFriendlyErrorMessage(e)
            );
        }
    }


    private static void viewMealDetailsConsole() {
        String mealId = CisUtility.getInputString(
                "Enter the meal ID"
        );

        if (mealId == null || mealId.trim().isEmpty()) {
            System.out.println("Please enter a meal ID.");
            return;
        }

        try {
            Meal meal = apiService.getMealById(mealId);
            if (meal == null) {
                System.out.println("No recipe found with ID: " + mealId);
                return;
            }
            displayMealDetails(meal);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println(
                    getFriendlyErrorMessage(e)
            );
        }
    }


    private static void displayMealSummary(Meal meal) {
        System.out.println("\n--------------------------------");
        System.out.println("Meal ID: " + meal.getIdMeal());
        System.out.println("Meal Name: " + meal.getStrMeal());
        System.out.println("Category: " + meal.getStrCategory());
        System.out.println("Cuisine: " + meal.getStrArea());
        System.out.println("Image: " + meal.getStrMealThumb());
        System.out.println("--------------------------------");
    }

    private static void displayMealDetails(Meal meal) {
        System.out.println("\n================================");
        System.out.println("         RECIPE DETAILS");
        System.out.println("================================");

        System.out.println("Meal ID: " + meal.getIdMeal());
        System.out.println("Meal Name: " + meal.getStrMeal());
        System.out.println("Category: " + meal.getStrCategory());
        System.out.println("Cuisine: " + meal.getStrArea());

        System.out.println("\n========== INGREDIENTS ==========");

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

        System.out.println("\n========== INSTRUCTIONS ==========");

        String instructions = meal.getStrInstructions();

        if (instructions == null || instructions.trim().isEmpty()) {
            System.out.println("No instructions available.");
        } else {
            System.out.println(instructions);
        }

        System.out.println("\n========== MEDIA ==========");

        System.out.println("Image URL: " + meal.getStrMealThumb());
        System.out.println("YouTube URL: " + meal.getStrYoutube());

        System.out.println("\n================================");
    }


    private static void searchMealsJOptionPane() {
        String searchTerm = JOptionPane.showInputDialog(
                null,
                "Enter a meal name to search:",
                "Recipe Search",
                JOptionPane.QUESTION_MESSAGE
        );

        if (searchTerm == null) {
            return;
        }

        if (searchTerm.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Please enter a meal name."
            );
            return;
        }

        try {
            MealResponse response =
                    apiService.searchMealsByName(searchTerm);

            List<Meal> meals = response.getMeals();

            if (meals == null || meals.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "No meals found."
                );
                return;
            }

            StringBuilder results = new StringBuilder();

            results.append("Search results for: ")
                    .append(searchTerm)
                    .append("\nMeals found: ")
                    .append(meals.size())
                    .append("\n\n");

            for (Meal meal : meals) {
                results.append("Meal ID: ")
                        .append(meal.getIdMeal())
                        .append("\nMeal Name: ")
                        .append(meal.getStrMeal())
                        .append("\nCategory: ")
                        .append(meal.getStrCategory())
                        .append("\nCuisine: ")
                        .append(meal.getStrArea())
                        .append("\n--------------------------------\n");
            }

            JOptionPane.showMessageDialog(
                    null,
                    results.toString(),
                    "Recipe Search Results",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    getFriendlyErrorMessage(e),
                    "API Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    private static void randomMealJOptionPane() {
        try {
            Meal meal = apiService.getRandomMeal();
            if (meal == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "No recipe was returned."
                );
                return;
            }

            StringBuilder details = new StringBuilder();

            details.append("Meal ID: ")
                    .append(meal.getIdMeal())
                    .append("\nMeal Name: ")
                    .append(meal.getStrMeal())
                    .append("\nCategory: ")
                    .append(meal.getStrCategory())
                    .append("\nCuisine: ")
                    .append(meal.getStrArea());

            details.append("\n\nINGREDIENTS\n");

            int count = 1;
            for (String ingredient : meal.getIngredientDetails()) {
                details.append(count++)
                        .append(". ")
                        .append(ingredient)
                        .append("\n");
            }

            details.append("\nINSTRUCTIONS\n")
                    .append(meal.getStrInstructions());

            details.append("\n\nImage URL: ")
                    .append(meal.getStrMealThumb());

            details.append("\nYouTube URL: ")
                    .append(meal.getStrYoutube());

            JOptionPane.showMessageDialog(
                    null,
                    details.toString(),
                    "Random Recipe",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    getFriendlyErrorMessage(e),
                    "API Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    private static void browseCategoriesJOptionPane() {
        try {
            List<MealCategory> categories =
                    apiService.getCategories();

            if (categories == null || categories.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "No categories available."
                );
                return;
            }

            String[] categoryNames = new String[categories.size()];

            for (int i = 0; i < categories.size(); i++) {
                categoryNames[i] =
                        categories.get(i).getStrCategory();
            }

            String selectedCategory = (String)
                    JOptionPane.showInputDialog(
                            null,
                            "Select a meal category:",
                            "Browse Categories",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            categoryNames,
                            categoryNames[0]
                    );

            if (selectedCategory == null) {
                return;
            }

            MealCategory category = null;

            for (MealCategory item : categories) {
                if (item.getStrCategory().equals(selectedCategory)) {
                    category = item;
                    break;
                }
            }

            if (category == null) {
                return;
            }

            MealResponse response =
                    apiService.getMealsByCategory(selectedCategory);

            List<Meal> meals = response.getMeals();

            StringBuilder results = new StringBuilder();

            results.append("Category: ")
                    .append(selectedCategory)
                    .append("\n\nDescription:\n")
                    .append(category.getStrCategoryDescription())
                    .append("\n\n");

            if (meals == null || meals.isEmpty()) {
                results.append("No meals found.");
            } else {
                results.append("Meals found: ")
                        .append(meals.size())
                        .append("\n\n");

                for (Meal meal : meals) {

                    results.append("Meal ID: ")
                            .append(meal.getIdMeal())
                            .append("\nMeal Name: ")
                            .append(meal.getStrMeal())
                            .append("\n--------------------------------\n");
                }
            }

            JOptionPane.showMessageDialog(
                    null,
                    results.toString(),
                    "Category Results",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    getFriendlyErrorMessage(e),
                    "API Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    private static void searchIngredientJOptionPane() {
        String ingredient = JOptionPane.showInputDialog(
                null,
                "Enter an ingredient:",
                "Ingredient Search",
                JOptionPane.QUESTION_MESSAGE
        );

        if (ingredient == null) {
            return;
        }

        if (ingredient.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Please enter an ingredient."
            );
            return;
        }

        try {
            MealResponse response =
                    apiService.getMealsByIngredient(ingredient);

            List<Meal> meals = response.getMeals();

            if (meals == null || meals.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "No meals found containing " + ingredient
                );
                return;
            }

            StringBuilder results = new StringBuilder();

            results.append("Ingredient: ")
                    .append(ingredient)
                    .append("\nMeals found: ")
                    .append(meals.size())
                    .append("\n\n");

            for (Meal meal : meals) {
                results.append("Meal ID: ")
                        .append(meal.getIdMeal())
                        .append("\nMeal Name: ")
                        .append(meal.getStrMeal())
                        .append("\nImage URL: ")
                        .append(meal.getStrMealThumb())
                        .append("\n--------------------------------\n");
            }

            JOptionPane.showMessageDialog(
                    null,
                    results.toString(),
                    "Ingredient Search Results",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    getFriendlyErrorMessage(e),
                    "API Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    private static void viewMealDetailsJOptionPane() {
        String mealId = JOptionPane.showInputDialog(
                null,
                "Enter the meal ID:",
                "Recipe Details",
                JOptionPane.QUESTION_MESSAGE
        );

        if (mealId == null) {
            return;
        }

        if (mealId.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Please enter a meal ID."
            );
            return;
        }

        try {
            Meal meal = apiService.getMealById(mealId);
            if (meal == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "No recipe found with ID: " + mealId
                );
                return;
            }

            StringBuilder details = new StringBuilder();

            details.append("MEAL INFORMATION\n\n")
                    .append("Meal ID: ")
                    .append(meal.getIdMeal())
                    .append("\nMeal Name: ")
                    .append(meal.getStrMeal())
                    .append("\nCategory: ")
                    .append(meal.getStrCategory())
                    .append("\nCuisine: ")
                    .append(meal.getStrArea());

            details.append("\n\nINGREDIENTS\n");

            List<String> ingredients = meal.getIngredientDetails();

            if (ingredients.isEmpty()) {
                details.append("No ingredients available.\n");
            } else {
                int count = 1;
                for (String ingredient : ingredients) {
                    details.append(count++)
                            .append(". ")
                            .append(ingredient)
                            .append("\n");
                }
            }

            details.append("\nCOOKING INSTRUCTIONS\n");

            String instructions = meal.getStrInstructions();

            if (instructions == null || instructions.trim().isEmpty()) {
                details.append("No instructions available.");
            } else {
                details.append(instructions);
            }

            details.append("\n\nMEDIA INFORMATION")
                    .append("\nImage URL: ")
                    .append(meal.getStrMealThumb())
                    .append("\nYouTube URL: ")
                    .append(meal.getStrYoutube());

            JOptionPane.showMessageDialog(
                    null,
                    details.toString(),
                    "Complete Recipe Details",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Invalid Meal ID",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    getFriendlyErrorMessage(e),
                    "API Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Converts technical API errors into user-friendly messages.
     *
     * @param exception the exception that occurred
     * @return a readable error message
     */
    private static String getFriendlyErrorMessage(Exception exception) {
        Throwable current = exception;

        while (current != null) {
            if (current instanceof HttpTimeoutException) {
                return "The API request timed out. Please try again.";
            }

            if (current instanceof UnknownHostException) {
                return "Unable to connect to the API. "
                        + "Please check your internet connection.";
            }

            if (current instanceof ConnectException) {
                return "The API server could not be reached. "
                        + "Please try again later.";
            }

            if (current instanceof IllegalArgumentException) {
                return current.getMessage();
            }

            if (current instanceof InterruptedException) {
                Thread.currentThread().interrupt();
                return "The API request was interrupted.";
            }

            current = current.getCause();
        }
        return "An unexpected error occurred. Please try again.";
    }

}
