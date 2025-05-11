package PresentationLayer.ShipmentsPL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransportDocumentModel {
    private Map<ItemModel, Integer> items;
    private SiteModel destination;

    public TransportDocumentModel(Map<ItemModel, Integer> items, SiteModel destination) {
        this.items = new HashMap<>(items);
        this.destination = destination;
    }

    public Map<ItemModel, Integer> getItems() {
        return items;
    }

    public void setItems(Map<ItemModel, Integer> items) {
        this.items = items;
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

    public int getItemQuantities(String itemName) {
        for (Map.Entry<ItemModel, Integer> entry : items.entrySet()) {
            ItemModel item = entry.getKey();
            if (item.getName().equals(itemName)) {
                return entry.getValue();
            }
        }
        return 0;
    }
}
