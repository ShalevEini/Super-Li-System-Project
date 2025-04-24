package DomainLayer;
import java.util.Map;

public class CategoryFacade {
    private Map<String, CategoryBL> categories;

    //singleton instance
    private static CategoryFacade instance = null;

    private CategoryFacade() {
        this.categories = new java.util.HashMap<>();
    }
    
    public static CategoryFacade getInstance() {
        if (instance == null) {
            instance = new CategoryFacade();
        }
        return instance;
    }


    public CategoryBL getCategory(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Category name cannot be null or empty");
            return null;
        }
        if (!categories.containsKey(name)) {
            System.out.println("Category not found: " + name);
            return null;
        }
        return categories.get(name);
    }

    public void addCategory(CategoryBL category) {
        if (category == null) {
            System.out.println("Category cannot be null");
            return;
        }
        if (categories.containsKey(category.getName())) {
            System.out.println("Category already exists: " + category.getName());
            return;
        }
        categories.put(category.getName(), category);
    }

    public void setDiscount(String categoryName, float discount) {
        CategoryBL category = categories.get(categoryName);

        if (discount < 0 || discount > 1) {
            System.out.println("Invalid discount value: " + discount);
            return;
        }
        if (category != null) {
            category.setDiscount(discount);
        } else {
            System.out.println("Category not found: " + categoryName);
        }
    }

    public void addSubCategory(String parentCategoryName, CategoryBL subCategory) {
        if (subCategory == null) {
            System.out.println("Subcategory cannot be null");
            return;
        }
        CategoryBL parentCategory = categories.get(parentCategoryName);
        if (parentCategory == null) {
            System.out.println("Parent category not found: " + parentCategoryName);
            return;
        }
        categories.putIfAbsent(subCategory.getName(), subCategory);
        parentCategory.addSubcategory(subCategory.getName());
    }
}