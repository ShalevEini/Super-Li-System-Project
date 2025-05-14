package DataAccessLayer;

import DataAccessLayer.Transport.ItemController;
import DataAccessLayer.Transport.ItemDAO;
import DomainLayer.ShipmentsBL.ItemBL;
import DomainLayer.ShipmentsBL.TransportDocumentBL;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TransportDocumentDAO {
    private int documentId;
    private int transportId;
    private String destinationAddress;
    private List<DocumentItemDAO> documentItems;

    private boolean isPersisted = false;
    private transient TransportDocumentController controller;

    public static final String CN_DOCUMENT_ID = "documentId";
    public static final String CN_TRANSPORT_ID = "transportId";
    public static final String CN_DESTINATION_ADDRESS = "destinationAddress";

    public TransportDocumentDAO(TransportDocumentBL docBL) {
        this.destinationAddress = docBL.getDestination().getAddress();
        this.controller = new TransportDocumentController();
        this.documentItems = new ArrayList<>();
        if (docBL.getItems() != null) {
            ItemController itemController = new ItemController();
            for (Map.Entry<ItemBL, Integer> entry : docBL.getItems().entrySet()) {
                ItemBL itemBL = entry.getKey();
                Integer quantity = entry.getValue();
                ItemDAO itemDAO = itemController.getItemByName(itemBL.getName());
                if(itemDAO != null && itemDAO.isPersisted()){
//                    this.documentItems.add(new DocumentItemDAO(0, itemDAO.getItemId(), quantity, itemBL.getWeight()));
                } else if (itemDAO == null) {
                    try {
                        ItemDAO newItemDAO = new ItemDAO(itemBL);
                        newItemDAO.persist();
//                        this.documentItems.add(new DocumentItemDAO(0, newItemDAO.getItemId(), quantity, itemBL.getWeight()));
                    } catch (Exception e) {
                        System.err.println("Error persisting new item " + itemBL.getName() + " for document: " + e.getMessage());
                    }
                } else {
//                    this.documentItems.add(new DocumentItemDAO(0, itemDAO.getItemId(), quantity, itemBL.getWeight()));
                }
            }
        }
    }

    public TransportDocumentDAO(int documentId, int transportId, String destinationAddress) {
        this.documentId = documentId;
        this.transportId = transportId;
        this.destinationAddress = destinationAddress;
        this.controller = new TransportDocumentController();
        this.documentItems = new ArrayList<>();
    }

    public int getDocumentId() { return documentId; }
    public int getTransportId() { return transportId; }
    public String getDestinationAddress() { return destinationAddress; }
    public List<DocumentItemDAO> getDocumentItems() { return new ArrayList<>(documentItems); }

    public void setDocumentId(int documentId) { this.documentId = documentId; }
    public void setTransportId(int transportId) { this.transportId = transportId; }
    public void setDestinationAddress(String destinationAddress) { this.destinationAddress = destinationAddress;}

    public void setDocumentItems(List<DocumentItemDAO> documentItems) {
        this.documentItems = new ArrayList<>(documentItems);
    }

    public void persist() throws Exception {
        if (isPersisted && documentId > 0) {
            System.out.println("TransportDocument (ID: " + documentId + ") already persisted. Updates handled by parent TransportDAO's persist method.");
            return;
        }
        if (this.transportId == 0 && !isPersisted) {
            throw new Exception("TransportID must be set before persisting a TransportDocument.");
        }

        controller.addTransportDocument(this);
        this.isPersisted = true;

        DocumentItemController dic = new DocumentItemController();
        dic.deleteItemsByDocumentId(this.documentId);
        for(DocumentItemDAO itemDAO : this.documentItems) {
            itemDAO.setDocumentId(this.documentId);
            itemDAO.persist();
        }
    }

    public void persistAfterLoad() {
        this.isPersisted = true;
    }

    public boolean isPersisted() {
        return isPersisted;
    }

//    public TransportDocumentBL toDomainObject(SiteDAO destinationSiteDAO) {
//        if (destinationSiteDAO == null) {
//            System.err.println("Warning: Null destinationSiteDAO provided for TransportDocumentDAO ID " + this.documentId);
//            return null;
//        }
//        SiteBL destBL = destinationSiteDAO.toDomainObject();
//        Map<ItemBL, Integer> domainItemsMap = new HashMap<>();
//
//        ItemController itemController = new ItemController();
//        for(DocumentItemDAO diDAO : this.documentItems) {
//            ItemDAO itemDAO = itemController.getItemById(diDAO.getItemId());
//            if (itemDAO != null) {
//                ItemBL itemBL = new ItemBL(itemDAO.getName(), diDAO.getItemWeightAtTimeOfShipment());
//                domainItemsMap.put(itemBL, diDAO.getQuantity());
//            } else {
//                System.err.println("Warning: Could not find ItemDAO for itemId " + diDAO.getItemId() + " in DocumentItem for docId " + this.documentId);
//            }
//        }
//        return new TransportDocumentBL(domainItemsMap, destBL);
//    }
}