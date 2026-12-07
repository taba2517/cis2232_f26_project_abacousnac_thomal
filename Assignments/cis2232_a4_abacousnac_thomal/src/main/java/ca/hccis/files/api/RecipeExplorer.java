package ca.hccis.files.api;

import ca.hccis.util.CisUtility;

import javax.swing.JOptionPane;
import java.util.List;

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
    }

    private static void randomMealConsole() {
    }

    private static void browseCategoriesConsole() {
    }

    private static void searchIngredientConsole() {
    }

    private static void viewMealDetailsConsole() {
    }

    private static void searchMealsJOptionPane() {
    }

    private static void randomMealJOptionPane() {
    }

    private static void browseCategoriesJOptionPane() {
    }

    private static void searchIngredientJOptionPane() {
    }

    private static void viewMealDetailsJOptionPane() {
    }
}
