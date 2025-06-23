package Inventory;

import BuisnessLayer.Inventory.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.lang.reflect.Field;
import static org.junit.jupiter.api.Assertions.*;

class ItemFacadeTest {
    private static ItemFacade itemFacade;

    @BeforeAll
    static void setUp() throws Exception {
        CategoryFacade.getInstance().DeleteAll();
        CategoryFacade.getInstance().CreateData();
        itemFacade=ItemFacade.getInstance();
        ItemFacade.getInstance().DeleteAll();
        ItemFacade.getInstance().CreateData();
    }
    @AfterAll
    static void AfterAll(){
        CategoryFacade.getInstance().DeleteAll();
        ItemFacade.getInstance().DeleteAll();
        CategoryFacade.getInstance().CreateData();
        ItemFacade.getInstance().CreateData();

    }
    @Test
    @DisplayName("Test getInstance returns non-null instance")
    void testGetInstance() {
        assertNotNull(itemFacade);
        assertSame(ItemFacade.getInstance(), ItemFacade.getInstance());
    }

    @Test
//    @DisplayName("Test getItems returns unmodifiable map")
    void testAddItem() {
        ItemBL itemBL=new ItemBL("10","10","10",100f,new String[0],0);
        itemFacade.addItem(itemBL);
        assertEquals(itemFacade.getItem("10"),itemBL);
    }
    @Test
//    @DisplayName("Test getItems returns unmodifiable map")
    void testAddItemFail() {
        ItemBL itemBL=new ItemBL("1","1","1",100f,new String[0],0);
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            itemFacade.addItem(itemBL);
        });
        assertEquals("Item already exists: 1", exception.getMessage());
    }

    @Test
//    @DisplayName("Test getItems returns unmodifiable map")
    void testGetItem() {
        ItemBL itemBL=itemFacade.getItem("1");
        assertEquals(itemBL.getName(),"1");
    }
    @Test
//    @DisplayName("Test getItems returns unmodifiable map")
    void testgetItemFail() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            ItemBL itemBL=itemFacade.getItem("11");
        });
        assertEquals("Item not found: 11", exception.getMessage());
    }

    @Test
//    @DisplayName("Test getItems returns unmodifiable map")
    void testSetDiscount() {
        itemFacade.setDiscount("1",0.1f);
        assertEquals(itemFacade.getItem("1").getDiscount(),0.1f);
    }
    @Test
//    @DisplayName("Test getItems returns unmodifiable map")
    void testSetDiscountFail_111() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            itemFacade.setDiscount("1",1.1f);
        });
        assertEquals("Invalid discount value: 1.1", exception.getMessage());

    }
    @Test
//    @DisplayName("Test getItems returns unmodifiable map")
    void testSetDiscountfailnotExit() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            itemFacade.setDiscount("12",0.1f);
        });
        assertEquals("Item not found: 12", exception.getMessage());
    }







    @Test
    @DisplayName("Test addToWearehouseCount")
    void testAddToWearehouseCount() throws Exception {

        itemFacade.addToWearehouseCount("1", 100);
        assertEquals(100, itemFacade.getItem("1").getWarehouseCount());
    }
    @Test
    @DisplayName("Test addToWearehouseCount")
    void testAddToWearehouseCountfail() throws Exception {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            itemFacade.addToWearehouseCount("2", -100);
        });
        assertEquals("Invalid amount to add: -100", exception.getMessage());
    }

    @Test
    @DisplayName("Test moveToShelf")
    void testMoveToShelf() throws Exception {
        // Create and add an item with proper constructor
        String name = "ShelfItem";
        String location = "Shelf Aisle";
        String manufacturer = "Shelf Manufacturer";
        float initialPrice = 75.0f;
        String[] categories = {};
        int minAmount = 0;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);
        itemFacade.addItem(testItem);
        itemFacade.addToWearehouseCount("ShelfItem", 100);
        itemFacade.moveToShelf("ShelfItem",60);
        assertEquals(60, itemFacade.getItem("ShelfItem").getShelfCount());
        assertEquals(40, itemFacade.getItem("ShelfItem").getWarehouseCount());
    }
    @Test
    @DisplayName("Test moveToShelf")
    void testMoveToShelffail() throws Exception {
        // Create and add an item with proper constructor
        String name = "ShelfItem1";
        String location = "Shelf Aisle";
        String manufacturer = "Shelf Manufacturer";
        float initialPrice = 75.0f;
        String[] categories = {};
        int minAmount = 0;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);
        itemFacade.addItem(testItem);
        itemFacade.addToWearehouseCount("ShelfItem1", 100);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            itemFacade.moveToShelf("ShelfItem1",110);
        });
        assertEquals("Not enough items in warehouse: ShelfItem1", exception.getMessage());
    }

    @Test
    @DisplayName("Test removeFromShelf")
    void testRemoveFromShelf() throws Exception {
        // Create and add an item with proper constructor
        String name = "RemoveItem";
        String location = "Remove Aisle";
        String manufacturer = "Remove Manufacturer";
        float initialPrice = 35.0f;
        String[] categories = {  };
        int minAmount = 8;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);


        itemFacade.addItem(testItem);
        itemFacade.addToWearehouseCount("RemoveItem", 100);
        itemFacade.moveToShelf("RemoveItem", 60);
        assertEquals(60, itemFacade.getItem("RemoveItem").getShelfCount());
        itemFacade.removeFromShelf("RemoveItem", 10);

        assertEquals(40, itemFacade.getItem("RemoveItem").getWarehouseCount());
        assertEquals(50, itemFacade.getItem("RemoveItem").getShelfCount());

    }
    @Test
    @DisplayName("Test removeFromShelf")
    void testRemoveFromShelfFail() throws Exception {
        // Create and add an item with proper constructor
        String name = "RemoveItem1";
        String location = "Remove Aisle";
        String manufacturer = "Remove Manufacturer";
        float initialPrice = 35.0f;
        String[] categories = {  };
        int minAmount = 8;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);


        itemFacade.addItem(testItem);
        itemFacade.addToWearehouseCount("RemoveItem1", 100);
        itemFacade.moveToShelf("RemoveItem1", 60);
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            itemFacade.removeFromShelf("RemoveItem1", 70);
        });
        assertEquals("Not enough items on shelf: RemoveItem1", exception.getMessage());


    }

    @Test
    @DisplayName("Test adding and retrieving DefectItem with specific DefectType")
    void testDefectItemWithType() {
        String name = "DefectItem";
        String location = "DefectItem";
        String manufacturer = "DefectItem";
        float initialPrice = 35.0f;
        String[] categories = {  };
        int minAmount = 8;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);
        itemFacade.addItem(testItem);
        itemFacade.addToWearehouseCount("DefectItem", 100);
        itemFacade.moveToShelf("DefectItem", 100);
        DefectItem item=new DefectItem("DefectItem",new Date(),10);
        itemFacade.addDefectItem(item);
        assertEquals(90, itemFacade.getItem("DefectItem").getShelfCount());
    }
    @Test
    @DisplayName("Test adding and retrieving DefectItem with specific DefectType")
    void testDefectItemWithTypeFail() {
        String name = "DefectItem1";
        String location = "DefectItem1";
        String manufacturer = "DefectItem1";
        float initialPrice = 35.0f;
        String[] categories = {  };
        int minAmount = 8;

        ItemBL testItem = new ItemBL(name, location, manufacturer, initialPrice, categories, minAmount);
        itemFacade.addItem(testItem);
        itemFacade.addToWearehouseCount("DefectItem1", 100);
        DefectItem item=new DefectItem("DefectItem1",new Date(),1000);
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            itemFacade.addDefectItem(item);
        });
        assertEquals("there is too much defected item", exception.getMessage());
    }
}