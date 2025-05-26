package DTO;

import Utils.DeliveryMethod;
import Utils.OrderStatus;
import java.time.LocalDate;
import java.util.Date;

public record OrderDTO(
        Integer id,
        int supplierId,
        String supplierName,
        SupplierContactDTO contact,
        Date orderDate,
        Date expectedDeliveryDate,
        DeliveryMethod deliveryMethod,
        OrderStatus status,
        double totalCost
) {
    public OrderDTO withId(int newId) {
        return new OrderDTO(newId, supplierId, supplierName, contact, orderDate,
                expectedDeliveryDate, deliveryMethod, status, totalCost);
    }
}
