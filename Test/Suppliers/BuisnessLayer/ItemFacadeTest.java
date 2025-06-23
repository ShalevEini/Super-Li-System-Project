package Suppliers.BuisnessLayer;

import BuisnessLayer.Suppliers.ItemBL;
import BuisnessLayer.Suppliers.ItemFacade;
import BuisnessLayer.Suppliers.OrderFacade;
import BuisnessLayer.Suppliers.SupplierFacade;
import DataAccessLayer.Suppliers.Database;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemFacadeTest {

    private static BuisnessLayer.Suppliers.ItemFacade facade;

    @BeforeAll
    static void setup() {
        try {
            Database.clearData();
            SupplierFacade.getInstance().clearAllData();
            ItemFacade.getInstance().clearAllData();
            OrderFacade.getInstance().clearAllData();

        }catch (Exception e){
        }
        SupplierFacade.getInstance().CreateDate();
        facade = ItemFacade.getInstance();
    }
    @AfterAll
    static void Afterup(){
        try {
            Database.clearData();
            SupplierFacade.getInstance().clearAllData();
            ItemFacade.getInstance().clearAllData();
            OrderFacade.getInstance().clearAllData();
            SupplierFacade.getInstance().CreateDate();

        }catch (Exception e){
        }
    }

    @Test
    void testAddItemSuccess() {
        int size =facade.getItems().get(1).size();
        BuisnessLayer.Suppliers.ItemBL item = facade.addItem("Milk", 101, 1, 5.0);
        assertEquals("Milk", item.getItemName());
        assertEquals(facade.getItems().get(1).size(),size+1);
    }

    @Test
    void testAddDuplicateItemThrows() {
        facade.addItem("water", 100, 1, 5.0);

        assertThrows(RuntimeException.class, () -> facade.addItem("water", 100, 1, 5.0));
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
        BuisnessLayer.Suppliers.ItemBL item = facade.addItem("Sugar", 200, 2, 2.0);
        facade.addDiscount(2, 200, 10, 0.15);
        assertEquals(0.15, item.getDiscount(10));
    }

    @Test
    void testRemoveItemSuccess() {
        facade.addItem("Honey", 300, 2, 7.0);
        ItemBL removed = facade.removeItem(2, 300);
        assertEquals("Honey", removed.getItemName());
    }
}
