package Ui.ViewModel.CategoryManager;

import PresentationLayer.Inventory.CategoryController;
import PresentationLayer.Inventory.CategoryPL;

import java.util.List;

public class CategoryManagerViewModel {
    private CategoryController categoryController=new CategoryController();
    public CategoryManagerViewModel(){}
    public boolean AddCategory(String name){
        boolean category= categoryController.addCategory(name);
        return category;
    }
    public boolean AddSubCategory(String parentCategoryName, String subcategoryName){
        boolean category= categoryController.addSubcategory(parentCategoryName, subcategoryName);
        return category;
    }
    public boolean setCategoryDiscount(String categoryName, float discount){
        boolean cat=categoryController.setCategoryDiscount(categoryName,discount);
        return cat;
    }
    public CategoryPL ViewCategory(String categoryName){
        CategoryPL categoryPL=categoryController.getCategory(categoryName);
        return categoryPL;
    }
    public boolean addItemToCategory(String categoryName, String itemName){
        boolean categoryPL=categoryController.addItemToCategory(categoryName,itemName);
        return categoryPL;
    }
    public List<CategoryPL> getAllCateogory(){
        return categoryController.getAllCategories();
    }
}
