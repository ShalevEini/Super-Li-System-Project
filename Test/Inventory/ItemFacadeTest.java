package Inventory;

import BuisnessLayer.Inventory.DefectItem;
import BuisnessLayer.Inventory.ItemBL;
import BuisnessLayer.Inventory.ItemFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.ArrayList;
import java.util.Map;
import java.lang.reflect.Field;
import static org.junit.jupiter.api.Assertions.*;

class ItemFacadeTest {
    private ItemFacade itemFacade;

    @BeforeEach
    void setUp() throws Exception {
        // Get singleton instance
        itemFacade = ItemFacade.getInstance();

        // Clear existing items
        Field itemsField = ItemFacade.class.getDeclaredField("items");
        itemsField.setAccessible(true);
        Map<String, ItemBL> items = (Map<String, ItemBL>) itemsField.get(itemFacade);
        items.clear();

        // Initialize DefectItems if null
        Field defectItemsField = ItemFacade.class.getDeclaredField("DefectItems");
        defectItemsField.setAccessible(true);
        if (defectItemsField.get(itemFacade) == null) {
            defectItemsField.set(itemFacade, new ArrayList<>());
        } else {
            ((ArrayList<DefectItem>) defectItemsField.get(itemFacade)).clear();
        }
    }

    @Test
    @DisplayName("Test getInstance returns non-null instance")
    void testGetInstance() {
        assertNotNull(itemFacade);
        assertSame(ItemFacade.getInstance(), ItemFacade.getInstance());
    }

    @Test
    @DisplayName("Test getItems returns unmodifiable map")
    void testGetItems() {
        Map<String, ItemBL> items = itemFacade.getItems();
        assertNotNull(items);
        assertTrue(items.isEmpty());
        assertThrows(UnsupportedOperationException.class, () -> items.put("Test", null));
    }

    @Test
    @DisplayName("Test getItem with non-existent item")
    void testGetNonExistentItem() {
        assertNull(itemFacade.getItem("NonExistentItem"));
    }

    @Test
    @DisplayName("Test addItem and getItem")
    void testAddAndGetItem() {
        // Create an item using proper constructor
        String name = "TestItem";
        String location = "Aisle 1";
        String manufacturer = "Test Manufacturer";
        float initialPrice = 10.0f;
        String[] categories = { "Test Category" };
        int minAmount = 5;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);

        itemFacade.addItem(testItem);

        ItemBL retrievedItem = itemFacade.getItem("TestItem");
        assertNotNull(retrievedItem);
        assertEquals("TestItem", retrievedItem.getName());
    }

    @Test
    @DisplayName("Test adding null item")
    void testAddNullItem() {
        int initialSize = itemFacade.getItems().size();
        itemFacade.addItem(null);
        assertEquals(initialSize, itemFacade.getItems().size());
    }

    @Test
    @DisplayName("Test adding duplicate item")
    void testAddDuplicateItem() {
        // Create first item with proper constructor
        String name = "DuplicateItem";
        String location = "Aisle 2";
        String manufacturer = "Duplicate Manufacturer";
        float initialPrice = 20.0f;
        String[] categories = { "Duplicate Category" };
        int minAmount = 10;

        ItemBL item1 = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);

        // Create second item with same name
        ItemBL item2 = new ItemBL(name, "Different Location", "Different Manufacturer", 30.0f,
                new String[] { "Different Category" }, 15);

        itemFacade.addItem(item1);
        itemFacade.addItem(item2);

        assertEquals(1, itemFacade.getItems().size());
    }

    @Test
    @DisplayName("Test setDiscount with invalid values")
    void testSetInvalidDiscount() {
        // Create and add an item
        String name = "DiscountItem";
        String location = "Discount Aisle";
        String manufacturer = "Discount Manufacturer";
        float initialPrice = 100.0f;
        String[] categories = { "Discount Category" };
        int minAmount = 5;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);

        itemFacade.addItem(testItem);

        // Test negative discount
        itemFacade.setDiscount("DiscountItem", -0.1f);

        // Test excessive discount
        itemFacade.setDiscount("DiscountItem", 1.5f);

        // Test valid discount
        itemFacade.setDiscount("DiscountItem", 0.5f);
    }

    @Test
    @DisplayName("Test addToWearehouseCount")
    void testAddToWearehouseCount() throws Exception {
        // Create and add an item with proper constructor
        String name = "WarehouseItem";
        String location = "Warehouse Aisle";
        String manufacturer = "Warehouse Manufacturer";
        float initialPrice = 50.0f;
        String[] categories = { "Warehouse Category" };
        int minAmount = 20;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);

        // Set initial warehouse count using reflection as it's not in constructor
        Field warehouseCountField = ItemBL.class.getDeclaredField("warehouseCount");
        warehouseCountField.setAccessible(true);
        warehouseCountField.set(testItem, 10);

        itemFacade.addItem(testItem);

        // Test invalid count
        itemFacade.addToWearehouseCount("WarehouseItem", 0);
        itemFacade.addToWearehouseCount("WarehouseItem", -5);

        // Test valid count
        itemFacade.addToWearehouseCount("WarehouseItem", 5);
        assertEquals(15, testItem.getWarehouseCount());
    }

    @Test
    @DisplayName("Test moveToShelf")
    void testMoveToShelf() throws Exception {
        // Create and add an item with proper constructor
        String name = "ShelfItem";
        String location = "Shelf Aisle";
        String manufacturer = "Shelf Manufacturer";
        float initialPrice = 75.0f;
        String[] categories = { "Shelf Category" };
        int minAmount = 15;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);

        // Set initial counts using reflection since we need specific values for test
        Field warehouseCountField = ItemBL.class.getDeclaredField("warehouseCount");
        warehouseCountField.setAccessible(true);
        warehouseCountField.set(testItem, 10);

        Field shelfCountField = ItemBL.class.getDeclaredField("shelfCount");
        shelfCountField.setAccessible(true);
        shelfCountField.set(testItem, 5);

        itemFacade.addItem(testItem);

        // Test moving items to shelf
        itemFacade.moveToShelf("ShelfItem", 3);
        assertEquals(7, testItem.getWarehouseCount());
        assertEquals(8, testItem.getShelfCount());

        // Test moving too many items
        itemFacade.moveToShelf("ShelfItem", 20);
        assertEquals(7, testItem.getWarehouseCount());
        assertEquals(8, testItem.getShelfCount());
    }

    @Test
    @DisplayName("Test removeFromShelf")
    void testRemoveFromShelf() throws Exception {
        // Create and add an item with proper constructor
        String name = "RemoveItem";
        String location = "Remove Aisle";
        String manufacturer = "Remove Manufacturer";
        float initialPrice = 35.0f;
        String[] categories = { "Remove Category" };
        int minAmount = 8;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);

        // Set initial shelf count using reflection
        Field shelfCountField = ItemBL.class.getDeclaredField("shelfCount");
        shelfCountField.setAccessible(true);
        shelfCountField.set(testItem, 10);

        itemFacade.addItem(testItem);

        // Test removing items from shelf
        itemFacade.removeFromShelf("RemoveItem", 3);
        assertEquals(7, testItem.getShelfCount());

        // Test removing too many items
        itemFacade.removeFromShelf("RemoveItem", 20);
        assertEquals(7, testItem.getShelfCount());
    }

    @Test
    @DisplayName("Test adding and retrieving DefectItem with specific DefectType")
    void testDefectItemWithType() {
        // Create test defect items with different types
        String itemName = "DefectTestItem";
        java.util.Date today = new java.util.Date();

        // Create a DAMAGED defect item
        DefectItem damagedItem = new DefectItem(itemName, today, 3, DefectItem.DefectType.DAMAGED);
        itemFacade.addDefectItem(damagedItem);

        // Create an EXPIRED defect item for the same product but with different type
        DefectItem expiredItem = new DefectItem(itemName, today, 2, DefectItem.DefectType.EXPIRED);
        itemFacade.addDefectItem(expiredItem);

        // Both should be stored separately since they have different types
        assertEquals(2, itemFacade.getDefectItems().size());

        // Test retrieving by type
        DefectItem retrievedDamaged = itemFacade.getDefectItem(itemName, today, DefectItem.DefectType.DAMAGED);
        DefectItem retrievedExpired = itemFacade.getDefectItem(itemName, today, DefectItem.DefectType.EXPIRED);

        assertNotNull(retrievedDamaged);
        assertNotNull(retrievedExpired);
        assertEquals(DefectItem.DefectType.DAMAGED, retrievedDamaged.getDefectType());
        assertEquals(DefectItem.DefectType.EXPIRED, retrievedExpired.getDefectType());
        assertEquals(3, retrievedDamaged.getAmount());
        assertEquals(2, retrievedExpired.getAmount());
    }
}