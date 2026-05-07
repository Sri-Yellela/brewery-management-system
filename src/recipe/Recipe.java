package recipe;

import inventory.IngredientQuantity;
import java.util.List;

public class Recipe {
    private final String name;
    private final List<IngredientQuantity> ingredients;
    private final String productionSteps;

    public Recipe(String name, List<IngredientQuantity> ingredients, String productionSteps) {
        this.name = name;
        this.ingredients = ingredients;
        this.productionSteps = productionSteps;
    }

    public String getName() {
        return name;
    }

    public List<IngredientQuantity> getIngredients() {
        return ingredients;
    }

    public String getProductionSteps() {
        return productionSteps;
    }
}
