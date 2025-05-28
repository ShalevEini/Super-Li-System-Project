package DomainLayer.Item;

import DataAccessLayer.Item.ItemController;
import DataAccessLayer.Item.ItemDAO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemFacade {
    private Map<String, ItemBL> itemBLMap=new HashMap<String, ItemBL>();
    private ItemController controller=new ItemController();
    public ItemFacade() {
//        LoadData();
    }

    public ItemBL addItem(String itemName,double weight ) {
        if(itemBLMap.containsKey(itemName)) {
            throw new RuntimeException("Item already exists so you can not add it ");
        }
        if(weight <= 0) {
            throw new RuntimeException("Weight cannot be negative");
        }
        ItemBL itemBL=new ItemBL(itemName,weight);
        itemBLMap.put(itemName, itemBL);
        return itemBL;
    }
    public ItemBL getItem(String itemName) {
        if(!itemBLMap.containsKey(itemName)){
            throw new RuntimeException("the item doesn't exist");
        }
        return itemBLMap.get(itemName);
    }
    public ItemBL removeItem(String itemName) {
        if(!itemBLMap.containsKey(itemName)) {
            throw new RuntimeException("Item does not exist so you can not delete it");
        }
        try {
            controller.deleteItemByName(itemName);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
        ItemBL itemBL=itemBLMap.get(itemName);
        itemBLMap.remove(itemName);
        return itemBL;
    }
    public void LoadData(){
        List<ItemDAO> list=controller.getAllItems();
        for(ItemDAO itemDAO:list){
            ItemBL itemBL=new ItemBL(itemDAO);
            itemBLMap.put(itemBL.getName(),itemBL);
        }
    }
    public List<ItemBL> getAllItems() {
        return new ArrayList<ItemBL>(itemBLMap.values());
    }
    public void DeleteAllData(){
        itemBLMap=new HashMap<>();
        controller.deleteAllData();
    }
    public void CreateData(){
        addItem("1",1);
        addItem("2",2);
        addItem("3",3);
        addItem("4",4);
        addItem("5",5);

    }
}
