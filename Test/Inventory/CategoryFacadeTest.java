package Inventory;

import BuisnessLayer.Inventory.CategoryBL;
import BuisnessLayer.Inventory.CategoryFacade;
import BuisnessLayer.Inventory.ItemFacade;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import DTO.Inventory.*;

class CategoryFacadeTest {

    private static CategoryFacade categoryFacade;

    @BeforeAll
    static void setUp() {
        categoryFacade=CategoryFacade.getInstance();
         categoryFacade.DeleteAll();
         categoryFacade.CreateData();
         ItemFacade.getInstance().DeleteAll();
        ItemFacade.getInstance().CreateData();

    }
    @AfterAll
    static void AfterAll(){
        categoryFacade.DeleteAll();
        categoryFacade.CreateData();
        ItemFacade.getInstance().DeleteAll();
        ItemFacade.getInstance().CreateData();
    }
    @Test
    void testSingletonInstance() {
        CategoryFacade anotherInstance = CategoryFacade.getInstance();
        assertSame(categoryFacade, anotherInstance, "CategoryFacade should be a singleton");
    }

    @Test
    void testAddCategory() {
        CategoryBL categoryBL=new CategoryBL("5",new ArrayList<>(),new ArrayList<>());
        categoryFacade.addCategory(categoryBL);
        assertEquals(categoryFacade.getCategory("5").getName(), "5");
    }
    @Test
    void testAddCategoryTheAlreadyExist() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            CategoryBL categoryBL=new CategoryBL("4",new ArrayList<>(),new ArrayList<>());
            categoryFacade.addCategory(categoryBL);
        });
        assertEquals("Category already exists: 4", exception.getMessage());
    }

    @Test
    void testGetCategoryNotFoundThrowsException() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            categoryFacade.getCategory("NonExistent");
        });

        assertEquals("Category not found: NonExistent", exception.getMessage());
    }
    @Test
    void testGetCategory() {
        assertEquals(categoryFacade.getCategory("2").getName(), "2");
    }
    @Test
    void testAddSubType() {
        CategoryBL categoryBL=new CategoryBL("6",new ArrayList<>(),new ArrayList<>());

        categoryFacade.addSubCategory("2",categoryBL);
        assertEquals(categoryFacade.getCategory("2").getSubcategories().get(0), "6");
    }


    @Test
    void testSetDiscountTest() {
        categoryFacade.setDiscount("1", 0.1f);
        assertEquals(categoryFacade.getCategory("1").getDiscount(), 0.1f);

    }

    @Test
    void testSetDiscountCategoryNotFound() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            categoryFacade.setDiscount("NonExistent", 0.2f);
        });
        assertEquals("Category not found: NonExistent", exception.getMessage());
    }
    @Test
    void testSetDiscountCategoryNotFoundMinus() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            categoryFacade.setDiscount("3", -0.2f);
        });
        assertEquals("Invalid discount value: -0.2", exception.getMessage());
    }

    @Test
    void testAddItemToCategory() {
        categoryFacade.addItemToCategory("1","1");
        assertEquals(categoryFacade.getCategory("1").getItems().get(0),"1" );

    }
    @Test
    void testAddItemToCategoryFail() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            categoryFacade.addItemToCategory("1","100");
        });
        assertEquals("Item not found: 100", exception.getMessage());

    }
}