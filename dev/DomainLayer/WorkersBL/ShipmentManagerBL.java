package DomainLayer.WorkersBL;

import General.Role;
import PresentationLayer.WorkersModels.ShipmentManagerModel;

public class ShipmentManagerBL extends WorkerBL{

    public ShipmentManagerBL(int id, String name, String address, String phoneNumber) {
        super(id, name, address, phoneNumber, Role.SHIPMENT_MANAGER);
    }

    public ShipmentManagerBL(ShipmentManagerModel shipmentManager) {
        super(shipmentManager.getId(), shipmentManager.getName(), shipmentManager.getAddress(), shipmentManager.getPhoneNumber(), Role.SHIPMENT_MANAGER);
    }
}
