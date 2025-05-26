package DTO;

import Utils.DeliveryMethod;

public record SupplierDTO(
        Integer id,
        String  name,
        String  bankAccount,
        DeliveryMethod deliveryMethod
) { }
