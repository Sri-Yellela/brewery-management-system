package inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventoryManagerTest {

    private InventoryManager inventoryManager;

    @BeforeEach
    void setUp() {
        inventoryManager = new InventoryManager();
    }

    @Test
    void testAddNewItem() {
        inventoryManager.addItem("Hops", 100, "ingredient");
        InventoryItem item = inventoryManager.getItem("Hops");
        assertNotNull(item, "Item should be added and not null");
        assertEquals(100, item.getQuantity(), "Item quantity should be 100");
    }

    @Test
    void testUpdateExistingItem() {
        inventoryManager.addItem("Hops", 100, "ingredient");
        boolean result = inventoryManager.updateItem("Hops", 50);
        InventoryItem item = inventoryManager.getItem("Hops");
        assertTrue(result, "Update should be successful");
        assertEquals(150, item.getQuantity(), "Item quantity should be updated to 150");
    }

    @Test
    void testUpdateNonExistingItem() {
        boolean result = inventoryManager.updateItem("Yeast", 50);
        assertFalse(result, "Update should fail for non-existing item");
    }

    @Test
    void testGetItemNotInInventory() {
        InventoryItem item = inventoryManager.getItem("Yeast");
        assertNull(item, "Should return null for item not in inventory");
    }
}
