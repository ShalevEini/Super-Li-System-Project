package PresentationLayer.ShipmentsPL;

import Service.TransportDocumentSL;
import Service.ItemSL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransportDocumentModel {
    private int documentNumber;
    private Map<ItemModel, Integer> items;
    private SiteModel destination;

    public TransportDocumentModel(int documentNumber, Map<ItemModel, Integer> items, SiteModel destination) {
        this.documentNumber = documentNumber;
        this.items = new HashMap<>(items);
        this.destination = destination;
    }

    public Map<ItemModel, Integer> getItems() {
        return items;
    }

    public void setItems(Map<ItemModel, Integer> items) {
        this.items = items;
    }

    public int getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(int documentNumber) {
        this.documentNumber = documentNumber;
    }

    public SiteModel getDestination() {
        return destination;
    }

    public void setDestination(SiteModel destination) {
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



    public String toString() {
        StringBuilder sb = new StringBuilder("Document #" + documentNumber + "\nItems:\n");
        for(Map.Entry<ItemModel, Integer> entry : items.entrySet()) {
            ItemModel item = entry.getKey();
            int quantity = entry.getValue();
            sb.append(item.toString()).append(" (").append(quantity).append(")\n");
        }
        return sb.toString();
    }
}
