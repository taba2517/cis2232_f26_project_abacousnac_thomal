package ca.hccis.files;

import ca.hccis.files.api.Meal;
import ca.hccis.files.api.MealApiService;
import ca.hccis.files.api.MealCategory;
import ca.hccis.files.api.MealResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Controller
public class RecipeController {

    private final MealApiService mealApiService = new MealApiService();

    // Recipe Explorer homepage
    @GetMapping("/recipes")
    public String recipes(Model model) {
        try {
            List<MealCategory> categories =
                    mealApiService.getCategories();

            model.addAttribute("categories", categories);

        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            model.addAttribute("error",
                    "Unable to retrieve recipe categories.");
        }

        return "recipes";
    }

    // Search recipes by name
    @GetMapping("/recipes/search")
    public String searchRecipes(
            @RequestParam("query") String query,
            Model model) {

        model.addAttribute("query", query);

        try {
            MealResponse response =
                    mealApiService.searchMealsByName(query);

            List<Meal> meals = response != null
                    && response.getMeals() != null
                    ? response.getMeals()
                    : Collections.emptyList();

            model.addAttribute("meals", meals);

        } catch (IOException e) {
            model.addAttribute("error",
                    "Unable to search recipes. Please try again.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            model.addAttribute("error",
                    "The recipe search was interrupted.");
        }

        return "recipes";
    }

    // Retrieve a random recipe
    @GetMapping("/recipes/random")
    public String randomRecipe(Model model) {

        try {
            Meal meal = mealApiService.getRandomMeal();
            model.addAttribute("randomMeal", meal);

        } catch (IOException e) {
            model.addAttribute("error",
                    "Unable to retrieve a random recipe.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            model.addAttribute("error",
                    "The random recipe request was interrupted.");
        }

        return "recipes";
    }

    // Browse all meal categories
    @GetMapping("/recipes/categories")
    public String categories(Model model) {

        try {
            List<MealCategory> categories =
                    mealApiService.getCategories();

            model.addAttribute("categories", categories);

        } catch (IOException e) {
            model.addAttribute("error",
                    "Unable to retrieve categories.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            model.addAttribute("error",
                    "The category request was interrupted.");
        }

        return "recipes";
    }

    // Search meals by category
    @GetMapping("/recipes/category")
    public String searchByCategory(
            @RequestParam("name") String category,
            Model model) {

        model.addAttribute("selectedCategory", category);

        try {
            MealResponse response =
                    mealApiService.getMealsByCategory(category);

            model.addAttribute("meals",
                    response != null && response.getMeals() != null
                            ? response.getMeals()
                            : Collections.emptyList());

        } catch (IOException e) {
            model.addAttribute("error",
                    "Unable to retrieve recipes for this category.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            model.addAttribute("error",
                    "The category search was interrupted.");
        }

        return "recipes";
    }

    // Search meals by ingredient
    @GetMapping("/recipes/ingredient")
    public String searchByIngredient(
            @RequestParam("name") String ingredient,
            Model model) {

        model.addAttribute("ingredient", ingredient);

        try {
            MealResponse response =
                    mealApiService.getMealsByIngredient(ingredient);

            model.addAttribute("meals",
                    response != null && response.getMeals() != null
                            ? response.getMeals()
                            : Collections.emptyList());

        } catch (IOException e) {
            model.addAttribute("error",
                    "Unable to retrieve recipes for this ingredient.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            model.addAttribute("error",
                    "The ingredient search was interrupted.");
        }

        return "recipes";
    }

    // Display complete recipe details
    @GetMapping("/recipes/{id}")
    public String recipeDetails(
            @PathVariable("id") String id,
            Model model) {

        try {
            Meal meal = mealApiService.getMealById(id);

            if (meal == null) {
                model.addAttribute("error",
                        "Recipe not found.");
            } else {
                model.addAttribute("meal", meal);
            }

        } catch (IOException e) {
            model.addAttribute("error",
                    "Unable to retrieve recipe details.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            model.addAttribute("error",
                    "The recipe request was interrupted.");
        }

        return "recipe-details";
    }
}
