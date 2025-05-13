package PresentationLayer.ShipmentsPL;

import DomainLayer.ShipmentsBL.ItemBL;
import DomainLayer.ShipmentsBL.TransportDocumentBL;
import PresentationLayer.BranchModel;
import Service.BranchSL;
import Service.TransportService.ItemSL;
import Service.TransportService.TransportDocumentSL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransportDocumentModel {
    private Map<ItemModel, Integer> items;
    private BranchModel destination;

    public TransportDocumentModel(Map<ItemModel, Integer> items, BranchModel destination) {
        this.items = new HashMap<>(items);
        this.destination = destination;
    }
    public TransportDocumentModel(TransportDocumentSL transportDocumentSL){
        Map<ItemSL,Integer> itemBLIntegerMap=transportDocumentSL.getItems();
        this.destination=new BranchModel(transportDocumentSL.getDestination());
        this.items = new HashMap<>();
        for (Map.Entry<ItemSL, Integer> entry : itemBLIntegerMap.entrySet()) {
            items.put(new ItemModel(entry.getKey()),entry.getValue());
        }
    }

    public Map<ItemModel, Integer> getItems() {
        return items;
    }

    public void setItems(Map<ItemModel, Integer> items) {
        this.items = items;
    }

    public BranchModel getDestination() {
        return destination;
    }

    public void setDestination(BranchModel destination) {
        this.destination = destination;
    }

    public double getItemTotalWeight() {
        double totalWeight = 0;
        for (Map.Entry<ItemModel, Integer> entry : items.entrySet()) {
            ItemModel item = entry.getKey();
            int quantity = entry.getValue();
            totalWeight += item.getWeight() * quantity;
        }
        return totalWeight;
    }

    public double removeItem(String itemName, int quantity) {
        double weightDiff = 0;
        for (Map.Entry<ItemModel, Integer> entry : items.entrySet()) {
            ItemModel item = entry.getKey();
            if (item.getName().equals(itemName)) {
                int storedAmount = entry.getValue();
                if (storedAmount <= quantity) {
                    items.remove(item);
                    weightDiff = storedAmount * item.getWeight();
                }
                else
                {
                    items.put(item, storedAmount - quantity);
                    weightDiff = quantity * item.getWeight();
                }
                break;
            }
        }
        return weightDiff;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Destination: ").append(destination.getBranchName()).append("\n");
        sb.append("Items:\n");
        for (Map.Entry<ItemModel, Integer> entry : items.entrySet()) {
            ItemModel item = entry.getKey();
            int quantity = entry.getValue();
            sb.append("  - ").append(item.getName())
                    .append(" (Weight per item: ").append(item.getWeight())
                    .append(" kg, Quantity: ").append(quantity)
                    .append(", Total: ").append(item.getWeight() * quantity).append(" kg)\n");
        }
        sb.append("Total Weight: ").append(getItemTotalWeight()).append(" kg\n");
        return sb.toString();
    }
}
