package DomainLayer;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.ArrayList;
import java.util.Date;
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
    void testAddAndGetItem() throws Exception {
        // Create an item using reflection to avoid assuming constructor
        ItemBL testItem = new ItemBL();
        Field nameField = ItemBL.class.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(testItem, "TestItem");
        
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
    void testAddDuplicateItem() throws Exception {
        // Create first item
        ItemBL item1 = new ItemBL();
        Field nameField = ItemBL.class.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(item1, "DuplicateItem");
        
        // Create second item with same name
        ItemBL item2 = new ItemBL();
        nameField.set(item2, "DuplicateItem");
        
        itemFacade.addItem(item1);
        itemFacade.addItem(item2);
        
        assertEquals(1, itemFacade.getItems().size());
    }
    
    @Test
    @DisplayName("Test setDiscount with invalid values")
    void testSetInvalidDiscount() throws Exception {
        // Create and add an item
        ItemBL testItem = new ItemBL();
        Field nameField = ItemBL.class.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(testItem, "DiscountItem");
        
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
        // Create and add an item
        ItemBL testItem = new ItemBL();
        Field nameField = ItemBL.class.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(testItem, "WarehouseItem");
        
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
        // Create and add an item
        ItemBL testItem = new ItemBL();
        Field nameField = ItemBL.class.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(testItem, "ShelfItem");
        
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
        // Create and add an item
        ItemBL testItem = new ItemBL();
        Field nameField = ItemBL.class.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(testItem, "RemoveItem");
        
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
}