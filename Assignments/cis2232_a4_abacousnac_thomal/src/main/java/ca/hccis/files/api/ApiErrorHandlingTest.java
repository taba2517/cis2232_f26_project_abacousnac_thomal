package ca.hccis.files.api;

public class ApiErrorHandlingTest {
    public static void main(String[] args) {
        MealApiService apiService = new MealApiService();

        System.out.println("================================");
        System.out.println("       API ERROR HANDLING");
        System.out.println("================================");

        // Test 1: Successful API request
        try {
            System.out.println("\nTEST 1: Successful request");
            String response = apiService.getJsonResponse(
                    "search.php?s=Arrabiata"
            );

            System.out.println("Request successful!");
            System.out.println("Response received: "
                    + !response.isEmpty());

        } catch (Exception e) {
            System.out.println("Request failed: " + e.getMessage());
        }

        // Test 2: Empty endpoint
        try {
            System.out.println("\nTEST 2: Empty endpoint");
            apiService.getJsonResponse("");
        } catch (Exception e) {
            System.out.println("Error handled correctly: "
                    + e.getMessage());
        }

        // Test 3: Null endpoint
        try {
            System.out.println("\nTEST 3: Null endpoint");
            apiService.getJsonResponse(null);
        } catch (Exception e) {
            System.out.println("Error handled correctly: "
                    + e.getMessage());
        }
        System.out.println("\n================================");
        System.out.println("       TESTING COMPLETED");
        System.out.println("================================");
    }
}
