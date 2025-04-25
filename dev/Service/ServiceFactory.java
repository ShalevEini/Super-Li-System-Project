package Service;

import DomainLayer.TransportFacade;

public class ServiceFactory {
    private TransportService transportService;

    public ServiceFactory() {
        TransportFacade transportFacade = new TransportFacade();
        this.transportService = new TransportService(transportFacade);
    }

    public TransportService getTransportService() {
        return transportService;
    }
}
