package DTO.Suppliers;

public record OrderItemDTO(
        int orderId,
        int supplierId,
        int catalogNumber,
        int quantity,
        double price
) { }
