package ca.hccis.files.api;

public class ApiConnectionTest {

    public static void main(String[] args) {

        MealApiService apiService = new MealApiService();

        try {

            System.out.println("Connecting to TheMealDB...");

            String response = apiService.getJsonResponse(
                    "search.php?s=Arrabiata"
            );

            System.out.println("Connection successful!");
            System.out.println("API Response:");
            System.out.println(response);

        } catch (Exception e) {

            System.out.println("Connection failed!");
            System.out.println(e.getMessage());

        }
    }
}
