package Ui.ViewModel.CategoryManager;

import PresentationLayer.Inventory.CategoryController;
import PresentationLayer.Inventory.CategoryPL;
import PresentationLayer.Inventory.ItemController;
import PresentationLayer.Inventory.ItemPL;

import java.util.List;
import java.util.Map;

public class CategoryManagerViewModel {
    private CategoryController categoryController=new CategoryController();
    private ItemController controller=new ItemController();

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
    public Map<String, ItemPL> getAllItems(){
        Map<String, ItemPL> items = controller.getAllItems();
        return items;
    }
}
