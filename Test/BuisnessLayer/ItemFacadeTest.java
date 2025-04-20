package BuisnessLayer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ItemFacadeTest {

    private ItemFacade facade;

    @BeforeEach
    void setUp() {
        facade = ItemFacade.getInstance();
        facade.getItems().clear(); // Reset state before each test
    }
    @Test
    void testAddItem() {
        ItemBL item = facade.addItem(1, 1001, 10, 12.5);

        List<ItemBL> itemsForSupplier = facade.getItemsOfSupplier(10);
        assertNotNull(itemsForSupplier);
        assertEquals(1, itemsForSupplier.size());
        assertEquals(item, itemsForSupplier.get(0));
    }

    @Test
    void testGetItem() {
        facade.addItem(1, 2001, 11, 15.0);
        facade.addItem(2, 2002, 11, 17.0);

        ItemBL item = facade.getItem(11, 2002);
        assertNotNull(item);
        assertEquals(2002, item.getSupplierCatalogNumber());
    }

    @Test
    void testGetItemNotFound() {
        facade.addItem(1, 3001, 12, 20.0);
        ItemBL item = facade.getItem(12, 9999); // Non-existent catalog number
        assertNull(item);
    }

    @Test
    void testRemoveItemInvalidIndex() {
        facade.addItem(1, 7001, 17, 15.0);

        ItemBL removed = null;
        try {
            removed = facade.removeItem(17, 5); // Invalid index
            fail("Expected IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException e) {
            assertNull(removed); // Still null
        }
    }

    @Test
    void testAddAndGetItem() {
        ItemBL item = facade.addItem(1, 1001, 5, 12.5);
        ItemBL retrieved = facade.getItem(5, 1001);
        assertEquals(item, retrieved);
    }

    @Test
    void testGetItemsOfSupplier() {
        facade.addItem(1, 2001, 9, 5.0);
        facade.addItem(2, 2002, 9, 10.0);
        List<ItemBL> items = facade.getItemsOfSupplier(9);
        assertEquals(2, items.size());
    }

    @Test
    void testRemoveItem() {
        facade.addItem(1, 3001, 12, 15.0);
        facade.addItem(2, 3002, 12, 20.0);
        ItemBL removed = facade.removeItem(12, 0); // remove at index
        assertNotNull(removed);
        assertEquals(1, facade.getItemsOfSupplier(12).size());
    }
}