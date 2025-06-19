package Ui.ViewModel;

import BuisnessLayer.Inventory.DefectItem;
import PresentationLayer.Inventory.CategoryController;
import PresentationLayer.Inventory.CategoryPL;
import PresentationLayer.Inventory.ItemController;
import PresentationLayer.Inventory.ItemPL;

import java.util.List;
import java.util.Map;

public class InventoryShowDATA {
    private ItemController controller=new ItemController();
    private CategoryController categoryController=new CategoryController();
    public InventoryShowDATA(){}

    public Map<String, ItemPL> getAllItems(){
        Map<String, ItemPL> items = controller.getAllItems();
        return items;
    }
    public List<CategoryPL> getAllCateogory(){
        return categoryController.getAllCategories();
    }
    public List<DefectItem> getAllTheDefectedItems(){
        return controller.getAllTheDefectedItems();
    }

}
