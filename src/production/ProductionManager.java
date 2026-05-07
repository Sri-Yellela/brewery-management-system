package production;

import inventory.InventoryManager;
import recipe.Recipe;
import recipe.RecipeLibrary;

public class ProductionManager {
    private final InventoryManager inventoryManager;
    private final RecipeLibrary recipeLibrary;

    public ProductionManager(InventoryManager inventoryManager, RecipeLibrary recipeLibrary) {
        this.inventoryManager = inventoryManager;
        this.recipeLibrary = recipeLibrary;
    }

    public void startProduction(String recipeName) {
        Recipe recipe = recipeLibrary.getRecipe(recipeName);
        if (recipe != null) {
            boolean success = new ProductionBatch(recipe, inventoryManager).produceBatch();
            if (!success) {
                System.out.println("Production failed due to insufficient ingredients.");
            }
        } else {
            System.out.println("Recipe not found: " + recipeName);
        }
    }
}