package DTO.Suppliers;

public record SupplierContactDTO(
        Integer supplierId,
        String  name,
        String  email,
        String  phone
) { }
