import inventory.IngredientQuantity;
import inventory.InventoryManager;
import production.ProductionManager;
import recipe.Recipe;
import recipe.RecipeLibrary;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryManager inventoryManager = new InventoryManager();
        RecipeLibrary recipeLibrary = new RecipeLibrary();
        ProductionManager productionManager = new ProductionManager(inventoryManager, recipeLibrary);

        // Sample inventory setup
        inventoryManager.addItem("Water", 1000, "ingredient");
        inventoryManager.addItem("Malt", 500, "ingredient");
        inventoryManager.addItem("Hops", 200, "ingredient");
        inventoryManager.addItem("Yeast", 50, "ingredient");

        // Sample recipe setup
        // Convert your array to a List for the Recipe constructor
        List<IngredientQuantity> aleIngredients = List.of(
                new IngredientQuantity("Water", 100),
                new IngredientQuantity("Malt", 50),
                new IngredientQuantity("Hops", 10),
                new IngredientQuantity("Yeast", 5)
        );
        Recipe aleRecipe = new Recipe("Ale", aleIngredients, "Mix ingredients and ferment.");

        // Add the recipe to the recipe library
        recipeLibrary.addRecipe(aleRecipe);

        // Print all recipes to let the user know what recipes are available
        System.out.println("Available recipes:");
        recipeLibrary.printRecipes();

        Scanner scanner = new Scanner(System.in);
        System.out.println("\nEnter recipe name to start production (e.g., 'Ale'):");
        String recipeName = scanner.nextLine();

        // Start production of the recipe if it exists
        productionManager.startProduction(recipeName);

        // Displaying inventory after production
        System.out.println("\nInventory after production:");
        inventoryManager.printInventory();
    }
}
