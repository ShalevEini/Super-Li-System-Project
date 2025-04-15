package PresentationLayer;

import domainLayer.*;
import service.DeliveryService;

public class DeliveryController {
    private DeliveryService deliveryService = new DeliveryService();

    public boolean createDelivery(Delivery delivery) {
        if (deliveryService.validateDelivery(delivery)) {
            deliveryService.saveDelivery(delivery);
            return true;
        }
        return false;
    }
}
