package Service;

import DomainLayer.ShipmentsBL.ItemBL;
import DomainLayer.ShipmentsBL.TransportDocumentBL;

import java.util.ArrayList;
import java.util.List;

public class TransportDocumentSL {
    private int documentNumber;
    private List<ItemSL> items;

    public TransportDocumentSL(TransportDocumentBL documentBL) {
        this.documentNumber = documentBL.getDocumentNumber();
        this.items = new ArrayList<>();
        for (ItemBL item : documentBL.getItems()) {
            this.items.add(new ItemSL(item));
        }
    }

    public int getDocumentNumber() {
        return documentNumber;
    }

    public List<ItemSL> getItems() {
        return items;
    }
}
