package Ui.ViewModel.ItemManagerInventory;

import BuisnessLayer.Inventory.DefectItem;
import PresentationLayer.Inventory.CategoryController;
import PresentationLayer.Inventory.CategoryPL;
import PresentationLayer.Inventory.ItemController;
import PresentationLayer.Inventory.ItemPL;

import java.util.List;
import java.util.Map;

public class ItemsManagerViewModel {
    private ItemController controller=new ItemController();
    private CategoryController categoryController=new CategoryController();
    public ItemsManagerViewModel(){}
    public boolean addItem(String name, String location, String manufacturer,
                           float initialPrice, String[] categories, int minAmount){
        boolean item= controller.addItem(name, location, manufacturer, initialPrice, categories, minAmount);
        return item;
    }
    public ItemPL ViewItem(String itemName){
        ItemPL itemPL=controller.getItem(itemName);
        return itemPL;
    }
    public boolean setItemDiscount(String itemName, float discount){
        boolean set=controller.setItemDiscount(itemName,discount);
        return set;
    }
    public boolean addStock(String itemName, int count){
        boolean set=controller.addStock(itemName, count);
        return set;
    }
    public  boolean moveToShelf(String itemName, int count){
        boolean set=controller.moveToShelf(itemName, count);
        return set;
    }
    public  boolean removeFromShelf(String itemName, int count){
        boolean set=controller.removeFromShelf(itemName, count);
        return set;
    }
    public  boolean reportDefectItem(String itemName, int count, DefectItem.DefectType defectType){
        boolean set=controller.reportDefectItem(itemName, count, defectType);
        return set;
    }
    public  Map<String,ItemPL> getAllItems(){
        Map<String, ItemPL> items = controller.getAllItems();
        return items;
    }
    public List<CategoryPL> getAllCateogory(){
        return categoryController.getAllCategories();
    }
    public boolean needsRestock(String Item){
        boolean needsRestock = controller.needsRestock(Item);
        return  needsRestock;
    }

}
