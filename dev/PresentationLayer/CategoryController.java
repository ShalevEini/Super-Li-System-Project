package PresentationLayer;

import java.util.ArrayList;
import java.util.List;
import DomainLayer.CategoryBL;
import DomainLayer.CategoryFacade;

public class CategoryController {
    private final CategoryFacade categoryFacade;

    public CategoryController() {
        this.categoryFacade = CategoryFacade.getInstance();
    }

    /**
     * Create a new category and add it to the system
     */
    public void addCategory(String name) {
        CategoryBL category = new CategoryBL(name, new ArrayList<>(), new ArrayList<>());
        categoryFacade.addCategory(category);
    }

    /**
     * Set a discount for a specific category
     * All items in this category will have this discount applied
     */
    public void setCategoryDiscount(String categoryName, float discount) {
        categoryFacade.setDiscount(categoryName, discount);
    }

    /**
     * Add a subcategory to a parent category
     */
    public void addSubcategory(String parentCategoryName, String subcategoryName) {
        CategoryBL subcategory = new CategoryBL(subcategoryName, new ArrayList<>(), new ArrayList<>());
        categoryFacade.addSubCategory(parentCategoryName, subcategory);
    }

    /**
     * Get a category by name
     */
    public CategoryBL getCategory(String categoryName) {
        return categoryFacade.getCategory(categoryName);
    }

    /**
     * Add an item to a category
     */
    public void addItemToCategory(String categoryName, String itemName) {
        CategoryBL category = categoryFacade.getCategory(categoryName);
        if (category != null) {
            category.addItem(itemName);
        }
    }

    /**
     * Get all items in a category
     */
    public List<String> getCategoryItems(String categoryName) {
        CategoryBL category = categoryFacade.getCategory(categoryName);
        if (category != null) {
            return category.getItems();
        }
        return new ArrayList<>();
    }

    /**
     * Get all subcategories of a category
     */
    public List<String> getSubcategories(String categoryName) {
        CategoryBL category = categoryFacade.getCategory(categoryName);
        if (category != null) {
            return category.getSubcategories();
        }
        return new ArrayList<>();
    }

    /**
     * Check if a category exists
     */
    public boolean categoryExists(String categoryName) {
        return categoryFacade.getCategory(categoryName) != null;
    }
}
