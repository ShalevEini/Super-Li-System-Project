package DTO.Suppliers;

import Utils.Suppliers.DeliveryMethod;
import Utils.Suppliers.OrderStatus;

import java.time.LocalDate;
import java.util.Date;

public record OrderDTO(
        Integer id,
        int supplierId,
        String supplierName,
        SupplierContactDTO contact,
        LocalDate orderDate,
        LocalDate expectedDeliveryDate,
        DeliveryMethod deliveryMethod,
        OrderStatus status,
        double totalCost
) {
    public OrderDTO withId(int newId) {
        return new OrderDTO(newId, supplierId, supplierName, contact, orderDate,
                expectedDeliveryDate, deliveryMethod, status, totalCost);
    }
}
