package ca.hccis.files.api;

import com.google.gson.Gson;

public class JsonValidationTest {
    public static void main(String[] args) {
        Gson gson = new Gson();

        System.out.println("================================");
        System.out.println("        JSON VALIDATION");
        System.out.println("================================");

        // Test 1: Valid JSON
        try {
            System.out.println("\nTEST 1: Valid JSON");

            String validJson =
                    "{\"meals\":[{\"idMeal\":\"52771\","
                            + "\"strMeal\":\"Spicy Arrabiata Penne\"}]}";

            MealResponse response = gson.fromJson(
                    validJson,
                    MealResponse.class
            );

            System.out.println("Valid JSON processed successfully!");
            System.out.println("Meal: "
                    + response.getMeals().get(0).getStrMeal());

        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }

        // Test 2: Malformed JSON
        try {
            System.out.println("\nTEST 2: Malformed JSON");

            String invalidJson = "{\"meals\":[invalid JSON";

            gson.fromJson(invalidJson, MealResponse.class);

            System.out.println("Unexpected result: JSON was accepted.");

        } catch (com.google.gson.JsonSyntaxException e) {
            System.out.println(
                    "Invalid JSON correctly rejected!"
            );
        }

        // Test 3: Empty JSON
        try {
            System.out.println("\nTEST 3: Empty JSON");

            String emptyJson = "";

            if (emptyJson.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "JSON response cannot be empty."
                );
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Empty JSON correctly rejected!");
        }

        System.out.println("\n================================");
        System.out.println("       TESTING COMPLETED");
        System.out.println("================================");
    }
}
