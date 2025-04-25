package Service;

import DomainLayer.TransportBL;
import DomainLayer.TransportFacade;

public class TransportService {
    private TransportFacade transportFacade;

    public TransportService(TransportFacade transportFacade) {
        this.transportFacade = transportFacade;
    }

    public TransportSL addTransport(int id, TransportBL transportBL) {
        return new TransportSL(transportFacade.addTransport(id, transportBL));
    }

    public TransportSL getTransport(int id) {
        return new TransportSL(transportFacade.getTransport(id));
    }

    public void removeTransport(int id) {
        transportFacade.removeTransport(id);
    }
}
