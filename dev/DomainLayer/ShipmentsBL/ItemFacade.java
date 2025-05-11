package DomainLayer.ShipmentsBL;

import java.util.HashMap;
import java.util.Map;

public class ItemFacade {
    private Map<String, ItemBL> itemBLMap=new HashMap<String, ItemBL>();
    public ItemFacade() {
    }
    public ItemBL addItem(String itemName,double weight ) {
        if(itemBLMap.containsKey(itemName)) {
            throw new RuntimeException("Item already exists");
        }
        if(weight <= 0) {
            throw new RuntimeException("Weight cannot be negative");
        }
        ItemBL itemBL=new ItemBL(itemName,weight);
        itemBLMap.put(itemName, itemBL);
        return itemBL;
    }
    public ItemBL getItem(String itemName) {
        return itemBLMap.get(itemName);
    }
    public ItemBL removeItem(String itemName) {
        if(!itemBLMap.containsKey(itemName)) {
            throw new RuntimeException("Item does not exist");
        }
        ItemBL itemBL=itemBLMap.get(itemName);
        itemBLMap.remove(itemName);
        return itemBL;
    }
}
