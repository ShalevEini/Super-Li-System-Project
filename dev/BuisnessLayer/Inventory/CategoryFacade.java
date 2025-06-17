package BuisnessLayer.Inventory;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import DTO.Inventory.CategoryDTO;
import DTO.Inventory.ItemCategoryDTO;
import DTO.Inventory.SubcategoriesDTO;
import DataAccessLayer.Inventory.Repository;

public class CategoryFacade {
    private final Repository repo;
    private Map<String, CategoryBL> categories;

    //singleton instance
    private static CategoryFacade instance = null;

    private CategoryFacade() {
        this.categories = new java.util.HashMap<>();
        try {
            repo = Repository.getInstance();
            loadData();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to obtain Repository", e);
        }
    }

    public static CategoryFacade getInstance() {
        if (instance == null) {
            instance = new CategoryFacade();
        }
        return instance;
    }

    private void loadData() {
        for (CategoryDTO category : repo.getAllCategories()) {
            List<ItemCategoryDTO> items = repo.getCategoryItems(category.name);
            List<SubcategoriesDTO> subcategories = repo.getSubcategories(category.name);
            CategoryBL categoryBL = new CategoryBL(category, items, subcategories);
            categories.put(categoryBL.getName(), categoryBL);
        }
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

        repo.saveCategory(category.toDTO());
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

        repo.setCategoryDiscount(categoryName, discount);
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

        SubcategoriesDTO dto = new SubcategoriesDTO();
        dto.category = parentCategoryName;
        dto.subcategory = subCategory.getName();
        repo.addSubcategory(dto);
    }
}