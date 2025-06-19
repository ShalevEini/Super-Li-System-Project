package BuisnessLayer.Inventory;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import BuisnessLayer.Inventory.ItemFacade;
import DTO.Inventory.CategoryDTO;
import DTO.Inventory.ItemCategoryDTO;
import DTO.Inventory.SubcategoriesDTO;
import DataAccessLayer.Inventory.Repository;
import PresentationLayer.Inventory.CategoryPL;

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
            if(category.name.equals("Computer"))
            {
                System.out.println();
            }
            List<ItemCategoryDTO> items = repo.getCategoryItems(category.name);
            List<SubcategoriesDTO> subcategories = repo.getSubcategories(category.name);
            CategoryBL categoryBL = new CategoryBL(category, items, subcategories);
            categories.put(categoryBL.getName(), categoryBL);
        }
        System.out.println();
    }


    public CategoryBL getCategory(String name) {
        if (name == null || name.isEmpty()) {
            throw  new RuntimeException("Category name cannot be null or empty");
        }
        if (!categories.containsKey(name)) {
            throw  new RuntimeException("Category not found: " + name);
        }
        return categories.get(name);
    }

    public void addCategory(CategoryBL category) {
        if (category == null) {
            throw  new RuntimeException("Category cannot be null");
        }
        if (categories.containsKey(category.getName())) {
            throw  new RuntimeException("Category already exists: " + category.getName());
        }
        categories.put(category.getName(), category);

        repo.saveCategory(category.toDTO());
    }

    public void setDiscount(String categoryName, float discount) {
        CategoryBL category = categories.get(categoryName);

        if (discount < 0 || discount > 1) {
            throw new RuntimeException("Invalid discount value: " + discount);
        }
        if (category != null) {
            category.setDiscount(discount);
        } else {
            throw new RuntimeException("Category not found: " + categoryName);
        }

        repo.setCategoryDiscount(categoryName, discount);
    }
    public List<CategoryBL> getAllCategories() {
        return new ArrayList<>(categories.values());
    }
    public CategoryBL addItemToCategory(String Category,String name){
        CategoryBL category = categories.get(Category);
        ItemBL item=ItemFacade.getInstance().getItem(name);
        category.addItem(name);
        repo.addItemCategory(name,Category);
        item.addCategory( Category);

        return category;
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
    public void DeleteAll(){
        repo.deleteAllCategories();
        categories=new HashMap<>();
    }
    public void CreateData(){
        CategoryBL categoryBL1=new CategoryBL("1",new ArrayList<>(),new ArrayList<>());
        CategoryBL categoryBL2=new CategoryBL("2",new ArrayList<>(),new ArrayList<>());
        CategoryBL categoryBL3=new CategoryBL("3",new ArrayList<>(),new ArrayList<>());
        CategoryBL categoryBL4=new CategoryBL("4",new ArrayList<>(),new ArrayList<>());
        addCategory(categoryBL1);
        addCategory(categoryBL2);
        addCategory(categoryBL3);
        addCategory(categoryBL4);

    }
}