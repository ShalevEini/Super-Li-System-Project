package DomainLayer;

import java.util.List;

public class TransportDocumentBL {
    private String documentNumber;
    private SiteBL destination;
    private List<ItemBL> items;

    public TransportDocumentBL(String documentNumber, SiteBL destination, List<ItemBL> items) {
        this.documentNumber = documentNumber;
        this.destination = destination;
        this.items = items;
    }

    // Getters
    public String getDocumentNumber() { return documentNumber; }
    public SiteBL getDestination() { return destination; }
    public List<ItemBL> getItems() { return items; }
}