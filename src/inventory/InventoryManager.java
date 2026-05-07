package inventory;
import java.util.ArrayList;
import java.util.List;

public class InventoryManager {
    private final List<InventoryItem> items = new ArrayList<>();

    public void addItem(String name, int quantity, String type) {
        // Check if the item already exists
        InventoryItem existingItem = getItem(name);
        if (existingItem != null) {
            // If it exists, update its quantity
            existingItem.updateQuantity(quantity);
        } else {
            // If not, add it as a new item
            items.add(new InventoryItem(name, quantity, type));
        }
    }

    public InventoryItem getItem(String name) {
        return items.stream()
                .filter(item -> item.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public boolean updateItem(String name, int quantityChange) {
        InventoryItem item = getItem(name);
        if (item != null) {
            item.updateQuantity(quantityChange);
            return true;
        } else {
            System.out.println("Item not found: " + name);
            return false;
        }
    }

    public void printInventory() {
        items.forEach(item -> System.out.println(item.getName() + " is of type " + item.getType() + " and has a quantity of " + item.getQuantity()));
    }

}