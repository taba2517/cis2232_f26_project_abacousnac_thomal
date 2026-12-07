package ca.hccis.files.api;

public class RandomMealTest {
    public static void main(String[] args) {
        MealApiService apiService = new MealApiService();
        try {
            System.out.println("================================");
            System.out.println("        RANDOM RECIPE");
            System.out.println("================================");

            System.out.println("\nSelecting a random recipe...");
            System.out.println("Please wait...\n");

            // Retrieve a random meal
            Meal meal = apiService.getRandomMeal();

            // Check whether a meal was returned
            if (meal == null) {
                System.out.println("No recipe was returned.");
            } else {
                System.out.println("Random recipe retrieved successfully!");

                System.out.println("\n================================");
                System.out.println("         RECIPE DETAILS");
                System.out.println("================================");

                System.out.println("Meal ID: "
                        + meal.getIdMeal());

                System.out.println("Meal Name: "
                        + meal.getStrMeal());

                System.out.println("Category: "
                        + meal.getStrCategory());

                System.out.println("Cuisine: "
                        + meal.getStrArea());

                System.out.println("Instructions: "
                        + meal.getStrInstructions());

                System.out.println("Image URL: "
                        + meal.getStrMealThumb());

                System.out.println("YouTube: "
                        + meal.getStrYoutube());

                System.out.println("\n================================");
            }
        } catch (Exception e) {
            System.out.println("An error occurred while retrieving a recipe.");
            System.out.println(e.getMessage());
        }
    }
}
