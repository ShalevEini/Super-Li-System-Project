package PresentationLayer;

import Service.TransportDocumentSL;
import Service.ItemSL;

import java.util.ArrayList;
import java.util.List;

public class TransportDocumentModel {
    private int documentNumber;
    private List<ItemModel> items;

    public TransportDocumentModel(TransportDocumentSL doc) {
        this.documentNumber = doc.getDocumentNumber();
        this.items = new ArrayList<>();
        for (ItemSL item : doc.getItems()) {
            this.items.add(new ItemModel(item));
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Document #" + documentNumber + "\nItems:\n");
        for (ItemModel item : items) {
            sb.append("- ").append(item.toString()).append("\n");
        }
        return sb.toString();
    }
}
