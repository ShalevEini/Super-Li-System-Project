package PresentationLayer;

import DomainLayer.ShipmentsBL.TransportBL;
import PresentationLayer.ShipmentsPL.TransportModel;
import Service.*;

public class BackendController {
    private final ServiceFactory factory;

    public BackendController() {
        factory = new ServiceFactory();
    }

    public TransportModel addTransport(int id, TransportBL transportBL) {
        TransportSL transportSL = factory.getTransportService().addTransport(id, transportBL);
        return new TransportModel(transportSL);
    }

    public TransportModel getTransport(int id) {
        TransportSL transportSL = factory.getTransportService().getTransport(id);
        return new TransportModel(transportSL);
    }

    public void removeTransport(int id) {
        factory.getTransportService().removeTransport(id);
    }
    /*
    public void CreateData() {
    }
     */
}
