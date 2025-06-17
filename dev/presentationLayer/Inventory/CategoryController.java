package PresentationLayer.Inventory;

import java.util.ArrayList;
import java.util.List;

import ServiceLayer.Inventory.Response;
import ServiceLayer.Inventory.CategorySL;
import ServiceLayer.ServiceFactory;

public class CategoryController {
    private final ServiceFactory serviceFactory;

    public CategoryController() {
        this.serviceFactory = ServiceFactory.getInstance();
    }

    /**
     * Create a new category and add it to the system
     */
    public void addCategory(String name) {
        Response<Void> response = serviceFactory.getCategoryService().addCategory(name);
        if (!response.isSuccess()) {
            System.out.println("Failed to add category: " + response.getMessage());
        }
    }

    /**
     * Set a discount for a specific category
     * All items in this category will have this discount applied
     */
    public void setCategoryDiscount(String categoryName, float discount) {
        Response<Void> response = serviceFactory.getCategoryService().setCategoryDiscount(categoryName, discount);
        if (!response.isSuccess()) {
            System.out.println("Failed to set category discount: " + response.getMessage());
        }
    }

    /**
     * Add a subcategory to a parent category
     */
    public void addSubcategory(String parentCategoryName, String subcategoryName) {
        Response<Void> response = serviceFactory.getCategoryService().addSubcategory(parentCategoryName, subcategoryName);
        if (!response.isSuccess()) {
            System.out.println("Failed to add subcategory: " + response.getMessage());
        }
    }

    /**
     * Get a category by name
     */
    public CategoryPL getCategory(String categoryName) {
        Response<CategorySL> response = serviceFactory.getCategoryService().getCategory(categoryName);
        if (!response.isSuccess()) {
            return null;
        }
        return new CategoryPL(response.getData());
    }

    /**
     * Add an item to a category
     */
    public void addItemToCategory(String categoryName, String itemName) {
        Response<Void> response = serviceFactory.getCategoryService().addItemToCategory(categoryName, itemName);
        if (!response.isSuccess()) {
            System.out.println("Failed to add item to category: " + response.getMessage());
        }
    }

    /**
     * Get all items in a category
     */
    public List<String> getCategoryItems(String categoryName) {
        Response<List<String>> response = serviceFactory.getCategoryService().getCategoryItems(categoryName);
        if (!response.isSuccess()) {
            return new ArrayList<>();
        }
        return response.getData();
    }

    /**
     * Get all subcategories of a category
     */
    public List<String> getSubcategories(String categoryName) {
        Response<List<String>> response = serviceFactory.getCategoryService().getSubcategories(categoryName);
        if (!response.isSuccess()) {
            return new ArrayList<>();
        }
        return response.getData();
    }

    /**
     * Check if a category exists
     */
    public boolean categoryExists(String categoryName) {
        Response<Boolean> response = serviceFactory.getCategoryService().categoryExists(categoryName);
        if (!response.isSuccess()) {
            System.out.println("Failed to check category existence: " + response.getMessage());
            return false;
        }
        return response.getData();
    }
}
