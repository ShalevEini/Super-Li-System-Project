package DomainLayer.Transport;

import DomainLayer.Item.ItemBL;
import DomainLayer.Branch.BranchBL;

import java.util.HashMap;
import java.util.Map;

public class TransportDocumentBL {
    private Map<ItemBL, Integer> items;//item-quantity
    private BranchBL destination;

    public TransportDocumentBL( Map<ItemBL,Integer> items, BranchBL destination) {
        this.items = new HashMap<>(items);
        this.destination = destination;
    }
    /*
    public TransportDocumentBL(TransportDocumentDAO transportDocumentDAO) {
        this.items = new HashMap<>();
        this.destination = new BranchBL(transportDocumentDAO.getDestination());
        for (Map.Entry<ItemBL, Integer> entry : transportDocumentDAO.getItems().entrySet()) {
            ItemBL item = new ItemBL(entry.getKey());
            int quantity = entry.getValue();
            items.put(item, quantity);
        }
    }
    */

//    public TransportDocumentBL(TransportDocumentModel transportDocument) {
//        this.destination = new SiteBL(transportDocument.getDestination());
//        this.items = new HashMap<>();
//        for (Map.Entry<ItemModel, Integer> entry : transportDocument.getItems().entrySet()) {
//            ItemBL item = new ItemBL(entry.getKey());
//            int quantity = entry.getValue();
//            items.put(item, quantity);
//        }
//    }

    public Map<ItemBL, Integer> getItems() {
        return items;
    }
    public int getNumber(String item){
        for(Map.Entry<ItemBL,Integer> entry:items.entrySet()){
            if (entry.getKey().getName().equals(item)){
                return  entry.getValue();
            }
        }
        return 0;
    }
    public void setItems(Map<ItemBL, Integer> items) {
        this.items = items;
    }

    public BranchBL getDestination() {
        return destination;
    }
    public void setDestination(BranchBL destination) {
        this.destination = destination;
    }

    public void addItemsWithQuantity(ItemBL item, int quantity) {
        items.put(item, items.getOrDefault(item, 0) + quantity);
    }

    public double getItemTotalWeight() {
        double totalWeight = 0;
        for (Map.Entry<ItemBL, Integer> entry : items.entrySet()) {
            ItemBL item = entry.getKey();
            int quantity = entry.getValue();
            totalWeight += item.getWeight() * quantity;
        }
        return totalWeight;
    }
    public void AddProduct(ItemBL item, Integer quantity) {
        if(items.containsKey(item)) {
            items.put(item, items.get(item) + quantity);
        }
        else {
            items.put(item, quantity);
        }
    }
    public  void removeProdcut(ItemBL item, Integer quantity) {
        if(items.containsKey(item)) {
            if (items.get(item) - quantity<0){
                throw  new RuntimeException("you remove too much item");
            }
            items.put(item, items.get(item) - quantity);
            if(items.get(item) == 0) {
                items.remove(item);
            }

        }
        else {
            throw  new IllegalArgumentException("Item not found");
        }
    }
    public Integer getNum(ItemBL item){
        if(items.containsKey(item)) {
            return items.get(item);
        }
        else {
            return 0;
        }
    }
    public boolean isEmpty(){
        return items.isEmpty();
    }


}
