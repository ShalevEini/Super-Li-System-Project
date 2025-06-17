package Inventory;

import BuisnessLayer.Inventory.CategoryBL;
import BuisnessLayer.Inventory.CategoryFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import DTO.Inventory.*;

class CategoryFacadeTest {

    private CategoryFacade categoryFacade;

    @BeforeEach
    void setUp() {
        categoryFacade = CategoryFacade.getInstance();
    }

    @Test
    void testSingletonInstance() {
        CategoryFacade anotherInstance = CategoryFacade.getInstance();
        assertSame(categoryFacade, anotherInstance, "CategoryFacade should be a singleton");
    }

    @Test
    void testAddCategoryNull() {
        categoryFacade.addCategory(null);
        assertNull(categoryFacade.getCategory(null), "Null category should not be added");
    }

    @Test
    void testGetCategoryNotFound() {
        assertNull(categoryFacade.getCategory("NonExistent"), "Non-existent category should return null");
    }

    @Test
    void testSetDiscountInvalid() {
        List<ItemCategoryDTO> items = new ArrayList<>();
        List<SubcategoriesDTO> subcategories = new ArrayList<>();
        CategoryBL category = new CategoryBL("Electronics",subcategories, items);
        categoryFacade.addCategory(category);

        categoryFacade.setDiscount("Electronics", 1.5f);
        assertNotEquals(1.5f, category.getDiscount(), "Invalid discount should not be set");
    }

    @Test
    void testSetDiscountCategoryNotFound() {
        categoryFacade.setDiscount("NonExistent", 0.2f);
        assertNull(categoryFacade.getCategory("NonExistent"), "Discount should not be set for non-existent category");
    }

    @Test
    void testAddSubCategoryNull() {
        List<ItemCategoryDTO> items = new ArrayList<>();
        List<SubcategoriesDTO> subcategories = new ArrayList<>();
        CategoryBL parentCategory = new CategoryBL("Electronics", subcategories, items);
        categoryFacade.addCategory(parentCategory);

        categoryFacade.addSubCategory("Electronics", null);
        assertFalse(parentCategory.getSubcategories().contains(null), "Null subcategory should not be added");
    }
}