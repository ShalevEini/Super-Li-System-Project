package DataAccessLayer;

public class DocumentItemDAO {
    private int documentId;
    private int itemId;
    private int quantity;
    private double itemWeightAtTimeOfShipment;

    private boolean isPersisted = false;
    private transient DocumentItemController controller;

    public static final String CN_DOCUMENT_ID = "documentId";
    public static final String CN_ITEM_ID = "itemId";
    public static final String CN_QUANTITY = "quantity";
    public static final String CN_ITEM_WEIGHT_AT_TIME = "itemWeightAtTimeOfShipment";

    public DocumentItemDAO(int documentId, int itemId, int quantity, double itemWeightAtTimeOfShipment) {
        this.documentId = documentId;
        this.itemId = itemId;
        this.quantity = quantity;
        this.itemWeightAtTimeOfShipment = itemWeightAtTimeOfShipment;
        this.controller = new DocumentItemController();
    }

    public int getDocumentId() { return documentId; }
    public int getItemId() { return itemId; }
    public int getQuantity() { return quantity; }
    public double getItemWeightAtTimeOfShipment() { return itemWeightAtTimeOfShipment; }

    public void setDocumentId(int documentId) { this.documentId = documentId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setItemWeightAtTimeOfShipment(double itemWeightAtTimeOfShipment) { this.itemWeightAtTimeOfShipment = itemWeightAtTimeOfShipment; }

    public void persist() throws Exception {
        if(isPersisted) {
            System.out.println("DocumentItem for docID " + documentId + " and itemID " + itemId + " already persisted. Updates are handled by re-persisting the parent TransportDocumentDAO.");
            return;
        }
        if (this.documentId == 0 && !isPersisted) {
            throw new Exception("DocumentID must be set before persisting a DocumentItem.");
        }
        if (this.itemId == 0 && !isPersisted) {
            throw new Exception("ItemID must be set before persisting a DocumentItem.");
        }
        controller.addDocumentItem(this);
        this.isPersisted = true;
    }

    public void persistAfterLoad() {
        this.isPersisted = true;
    }

    public boolean isPersisted() {
        return isPersisted;
    }
}