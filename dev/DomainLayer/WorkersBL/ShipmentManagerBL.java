package DomainLayer.WorkersBL;

import General.Role;

public class ShipmentManagerBL extends WorkerBL{

    public ShipmentManagerBL(int id, String name, String address, String phoneNumber) {
        super(id, name, address, phoneNumber, Role.SHIPMENT_MANAGER);
    }

    public ShipmentManagerBL(ShipmentManagerBL shipmentManagerBL) {
        super(shipmentManagerBL.getId(), shipmentManagerBL.getName(), shipmentManagerBL.getAddress(), shipmentManagerBL.getPhoneNumber(), Role.SHIPMENT_MANAGER);
    }
}
