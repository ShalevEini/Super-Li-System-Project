package PresentationLayer.Screens;

import DomainLayer.FacadeBL;
import PresentationLayer.WorkersModels.ShipmentManagerModel;

public class ShipmentManagerScreen implements Screen {
    private final ShipmentManagerModel shipmentManagerModel;
    private final FacadeBL facade;
    @Override
    public void show() {
        System.out.println("Shipment Manager Screen");
        // Implement the logic to display the shipment manager screen
    }
}
