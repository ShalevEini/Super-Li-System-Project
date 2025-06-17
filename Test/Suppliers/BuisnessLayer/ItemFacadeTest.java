package Suppliers.BuisnessLayer;

import BuisnessLayer.Suppliers.ItemBL;
import BuisnessLayer.Suppliers.ItemFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemFacadeTest {

    private BuisnessLayer.Suppliers.ItemFacade facade;

    @BeforeEach
    void setup() {
        facade = ItemFacade.getInstance();
        facade.getItems().clear();
    }

    @Test
    void testAddItemSuccess() {
        BuisnessLayer.Suppliers.ItemBL item = facade.addItem("Milk", 101, 1, 5.0);
        assertEquals("Milk", item.getItemName());
        assertEquals(1, facade.getItems().get(1).size());
    }

    @Test
    void testAddDuplicateItemThrows() {
        facade.addItem("Milk", 101, 1, 5.0);
        assertThrows(RuntimeException.class, () -> facade.addItem("Milk", 101, 1, 5.0));
    }

    @Test
    void testGetItemSuccess() {
        facade.addItem("Bread", 102, 2, 3.0);
        BuisnessLayer.Suppliers.ItemBL item = facade.getItem(2, 102);
        assertEquals("Bread", item.getItemName());
    }

    @Test
    void testGetItemNotFoundThrows() {
        assertThrows(RuntimeException.class, () -> facade.getItem(9, 999));
    }

    @Test
    void testAddDiscountToItem() {
        BuisnessLayer.Suppliers.ItemBL item = facade.addItem("Sugar", 200, 3, 2.0);
        facade.addDiscount(3, 200, 10, 0.15);
        assertEquals(0.15, item.getDiscount(10));
    }

    @Test
    void testRemoveItemSuccess() {
        facade.addItem("Honey", 300, 4, 7.0);
        ItemBL removed = facade.removeItem(4, 300);
        assertEquals("Honey", removed.getItemName());
    }
}
