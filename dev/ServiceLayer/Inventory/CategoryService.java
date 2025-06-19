package ServiceLayer.Inventory;

import BuisnessLayer.Inventory.CategoryBL;
import BuisnessLayer.Inventory.CategoryFacade;
import java.util.ArrayList;
import java.util.List;

public class CategoryService {

    private CategoryFacade categoryFacade;
    private static CategoryService instance;

    private CategoryService(CategoryFacade categoryFacade) {
        this.categoryFacade = categoryFacade;
    }

    public static CategoryService getInstance(CategoryFacade categoryFacade) {
        if (instance == null) {
            instance = new CategoryService(categoryFacade);
        }
        return instance;
    }

    /**
     * Create a new category and add it to the system
     */
    public Response<Void> addCategory(String name) {
        try {
            CategoryBL category = new CategoryBL(name, new ArrayList<>(), new ArrayList<>());
            categoryFacade.addCategory(category);
            return Response.success(null);
        } catch (Exception e) {
            return Response.failure("Failed to add category: " + e.getMessage());
        }
    }

    /**
     * Set a discount for a specific category
     * All items in this category will have this discount applied
     */
    public Response<Void> setCategoryDiscount(String categoryName, float discount) {
        try {
            categoryFacade.setDiscount(categoryName, discount);
            return Response.success(null);
        } catch (Exception e) {
            return Response.failure("Failed to set category discount: " + e.getMessage());
        }
    }

    /**
     * Add a subcategory to a parent category
     */
    public Response<Void> addSubcategory(String parentCategoryName, String subcategoryName) {
        try {
            CategoryBL subcategory = new CategoryBL(subcategoryName, new ArrayList<>(), new ArrayList<>());
            categoryFacade.addSubCategory(parentCategoryName, subcategory);
            return Response.success(null);
        } catch (Exception e) {
            return Response.failure("Failed to add subcategory: " + e.getMessage());
        }
    }

    /**
     * Get a category by name
     */
    public Response<CategorySL> getCategory(String categoryName) {
        try {
            CategoryBL category = categoryFacade.getCategory(categoryName);
            if (category == null) {
                return Response.failure("Category not found");
            }
            return Response.success(new CategorySL(category));
        } catch (Exception e) {
            return Response.failure("Failed to get category: " + e.getMessage());
        }
    }

    /**
     * Add an item to a category
     */
    public Response<Void> addItemToCategory(String categoryName, String itemName) {
        try {
            CategoryBL category = categoryFacade.addItemToCategory( categoryName, itemName);
            if (category != null) {
//                category.addItem(itemName);
                return Response.success(null);
            }
            return Response.failure("Category not found");
        } catch (Exception e) {
            return Response.failure("Failed to add item to category: " + e.getMessage());
        }
    }

    /**
     * Get all items in a category
     */
    public Response<List<String>> getCategoryItems(String categoryName) {
        try {
            CategoryBL category = categoryFacade.getCategory(categoryName);
            if (category != null) {
                return Response.success(category.getItems());
            }
            return Response.failure("Category not found");
        } catch (Exception e) {
            return Response.failure("Failed to get category items: " + e.getMessage());
        }
    }

    /**
     * Get all subcategories of a category
     */
    public Response<List<String>> getSubcategories(String categoryName) {
        try {
            CategoryBL category = categoryFacade.getCategory(categoryName);
            if (category != null) {
                return Response.success(category.getSubcategories());
            }
            return Response.failure("Category not found");
        } catch (Exception e) {
            return Response.failure("Failed to get subcategories: " + e.getMessage());
        }
    }

    /**
     * Check if a category exists
     */
    public Response<Boolean> categoryExists(String categoryName) {
        try {
            boolean exists = categoryFacade.getCategory(categoryName) != null;
            return Response.success(exists);
        } catch (Exception e) {
            return Response.failure("Failed to check category existence: " + e.getMessage());
        }
    }
    public Response<List<CategorySL>> getAllCategories(){
        try {
            List<CategoryBL> categoryBLS=categoryFacade.getAllCategories();
            List<CategorySL> categorySLS=new ArrayList<>();
            for(CategoryBL categoryBL:categoryBLS){
                categorySLS.add(new CategorySL(categoryBL));
            }
            return Response.success(categorySLS);
        }catch (Exception e){
            return Response.failure(e.getMessage());
        }
    }
}
