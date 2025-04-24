package DomainLayer;

import java.util.Dictionary;
import java.util.Hashtable;

public class TransportDocumentFacade {
    private Dictionary <String, TransportDocumentBL> transportDocuments;
    public TransportDocumentFacade() {
        this.transportDocuments = new Hashtable<String, TransportDocumentBL>();
    }
    public TransportDocumentBL getTransportDocument(String documentNumber) {
        return transportDocuments.get(documentNumber);
    }
    public void addTransportDocument(String documentNumber, TransportDocumentBL transportDocument) {
        transportDocuments.put(documentNumber, transportDocument);
    }
    public void removeTransportDocument(String documentNumber) {
        transportDocuments.remove(documentNumber);
    }
    public void updateTransportDocument(String documentNumber, TransportDocumentBL transportDocument) {
        transportDocuments.put(documentNumber, transportDocument);
    }
    public Dictionary<String, TransportDocumentBL> getAllTransportDocuments() {
        return transportDocuments;
    }
}
