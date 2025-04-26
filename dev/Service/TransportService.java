package Service;

import DomainLayer.ShipmentsBL.TransportBL;
import DomainLayer.FacadeBL;

public class TransportService {
    private FacadeBL transportFacade;

    public TransportService(FacadeBL transportFacade) {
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
