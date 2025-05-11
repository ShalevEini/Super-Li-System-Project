package Service.TransportService;

import DomainLayer.ShipmentsBL.ItemBL;
import DomainLayer.ShipmentsBL.TransportDocumentBL;
import PresentationLayer.ShipmentsPL.ItemModel;
import PresentationLayer.ShipmentsPL.TransportDocumentModel;

import java.util.HashMap;
import java.util.Map;

public class TransportDocumentSL {
    private Map<ItemSL, Integer> items;//item-quantity
    private SiteSL destination;

    public TransportDocumentSL( Map<ItemSL,Integer> items, SiteSL destination) {
        this.items = new HashMap<>(items);
        this.destination = destination;
    }
    public TransportDocumentSL(TransportDocumentBL transportDocumentBL){
        Map<ItemBL,Integer> itemBLIntegerMap=transportDocumentBL.getItems();
        this.destination=new SiteSL(transportDocumentBL.getDestination());
        this.items = new HashMap<>();
        for (Map.Entry<ItemBL, Integer> entry : itemBLIntegerMap.entrySet()) {
            items.put(new ItemSL(entry.getKey()),entry.getValue());
        }


    }



    public Map<ItemSL, Integer> getItems() {
        return items;
    }
    public void setItems(Map<ItemSL, Integer> items) {
        this.items = items;
    }

    public SiteSL getDestination() {
        return destination;
    }
    public void setDestination(SiteSL destination) {
        this.destination = destination;
    }

    public void addItemsWithQuantity(ItemSL item, int quantity) {
        items.put(item, items.getOrDefault(item, 0) + quantity);
    }

    public double getItemTotalWeight() {
        double totalWeight = 0;
        for (Map.Entry<ItemSL, Integer> entry : items.entrySet()) {
            ItemSL item = entry.getKey();
            int quantity = entry.getValue();
            totalWeight += item.getWeight() * quantity;
        }
        return totalWeight;
    }
    public void AddProduct(ItemSL item, Integer quantity) {
        if(items.containsKey(item)) {
            items.put(item, items.get(item) + quantity);
        }
        else {
            items.put(item, quantity);
        }
    }
    public  void removeProdcut(ItemSL item, Integer quantity) {
        if(items.containsKey(item)) {
            items.put(item, items.get(item) - quantity);
            if(items.get(item) <= 0) {
                items.remove(item);
            }
        }
        else {
            throw  new IllegalArgumentException("Item not found");
        }
    }


}
