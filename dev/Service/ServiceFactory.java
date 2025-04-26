package Service;

import DomainLayer.FacadeBL;

public class ServiceFactory {
    private TransportService transportService;

    public ServiceFactory() {
        FacadeBL transportFacade = new FacadeBL();
        this.transportService = new TransportService(transportFacade);
    }

    public TransportService getTransportService() {
        return transportService;
    }
}
