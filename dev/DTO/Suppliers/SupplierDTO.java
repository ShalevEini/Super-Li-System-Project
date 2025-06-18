package DTO.Suppliers;

import Utils.Suppliers.DeliveryMethod;

public record SupplierDTO(
        Integer id,
        String  name,
        String  bankAccount,
        DeliveryMethod deliveryMethod,
        String phone,
        String email
) { }
