package inventory;

public class InventoryItem {
    private final String name;
    private int quantity;
    private final String type;

    public InventoryItem(String name, int quantity, String type) {
        this.name = name;
        this.quantity = quantity;
        this.type = type;
    }

    public void updateQuantity(int change) {
        this.quantity += change;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return name + " (" + type + "), Quantity: " + quantity;
    }
}