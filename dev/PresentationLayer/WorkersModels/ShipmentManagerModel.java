package PresentationLayer.WorkersModels;

import General.Role;

public class ShipmentManagerModel extends WorkerModel{
    public ShipmentManagerModel(int id, String name, String address, String phoneNumber) {
        super(id, name, address, phoneNumber, Role.SHIPMENT_MANAGER);
    }


}
