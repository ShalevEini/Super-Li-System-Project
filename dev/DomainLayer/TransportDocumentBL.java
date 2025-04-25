package DomainLayer;
import java.util.List;

public class TransportDocumentBL {
    private int documentNumber;
    private List<ItemBL> items;

    public TransportDocumentBL(int documentNumber, List<ItemBL> items) {
        this.documentNumber = documentNumber;
        this.items = items;
    }

    public int getDocumentNumber() { return documentNumber; }
    public void setDocumentNumber(int documentNumber) { this.documentNumber = documentNumber; }

    public List<ItemBL> getItems() { return items; }
    public void setItems(List<ItemBL> items) { this.items = items; }
}
