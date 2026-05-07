package production;

import inventory.IngredientQuantity;
import inventory.InventoryItem;
import inventory.InventoryManager;
import recipe.Recipe;

class ProductionBatch {
    private final Recipe recipe;
    private final InventoryManager inventoryManager;

    public ProductionBatch(Recipe recipe, InventoryManager inventoryManager) {
        this.recipe = recipe;
        this.inventoryManager = inventoryManager;
    }
    public void printProductionSteps() {
        System.out.println(recipe.getProductionSteps());
    }
    public boolean produceBatch() {
        for (IngredientQuantity ingredient : recipe.getIngredients()) {
            InventoryItem item = inventoryManager.getItem(ingredient.ingredientName());
            printProductionSteps();
            if (item == null || item.getQuantity() < ingredient.quantity()) {
                System.out.println("Not enough " + ingredient.ingredientName() + " to produce " + recipe.getName());
                return false;
            }
        }

        recipe.getIngredients().forEach(ingredient ->
                inventoryManager.updateItem(ingredient.ingredientName(), -ingredient.quantity())
        );

        System.out.println("Production of " + recipe.getName() + " completed.");
        return true;
    }
}