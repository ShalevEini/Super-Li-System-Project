package DTO.Suppliers;

import java.time.LocalDate;

public record OrderItemDTO(
        int orderId,
        int supplierId,
        int catalogNumber,
        int quantity,
        double price,
        LocalDate orderDate

) { }
