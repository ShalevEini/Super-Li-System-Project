package DomainLayer.ShipmentsBL;

import java.util.HashMap;
import java.util.Map;

public class TransportDocumentBL {
    private int documentNumber;
    private Map<ItemBL, Integer> items;//item-quantity
    private SiteBL destination;

    public TransportDocumentBL(int documentNumber, Map<ItemBL,Integer> items, SiteBL destination) {
        this.documentNumber = documentNumber;
        this.items = new HashMap<>(items);
        this.destination = destination;
    }

    public TransportDocumentBL(TransportDocumentBL transportDocument) {
        this.documentNumber = transportDocument.getDocumentNumber();
        this.destination = new SiteBL(transportDocument.getDestination());
        this.items = new HashMap<>();
        for (Map.Entry<ItemBL, Integer> entry : transportDocument.getItems().entrySet()) {
            ItemBL item = new ItemBL(entry.getKey());
            int quantity = entry.getValue();
            items.put(item, quantity);
        }
    }

    public int getDocumentNumber() { return documentNumber; }
    public void setDocumentNumber(int documentNumber) { this.documentNumber = documentNumber; }

    public Map<ItemBL, Integer> getItems() {
        return items;
    }
    public void setItems(Map<ItemBL, Integer> items) {
        this.items = items;
    }

    public SiteBL getDestination() {
        return destination;
    }
    public void setDestination(SiteBL destination) {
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


}
