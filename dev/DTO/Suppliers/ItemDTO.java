package DTO.Suppliers;


public record ItemDTO(
        int     supplierId,
        int     supplierCatalogNumber,
        String  itemName,
        double  price
) { }
