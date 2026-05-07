package recipe;

import java.util.ArrayList;
import java.util.List;

public class RecipeLibrary {
    private final List<Recipe> recipes = new ArrayList<>();

    public void addRecipe(Recipe recipe) {
        recipes.add(recipe);
    }

    public Recipe getRecipe(String name) {
        return recipes.stream()
                .filter(recipe -> recipe.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public void printRecipes() {
        recipes.forEach(recipe -> System.out.println(recipe.getName()));
    }
}