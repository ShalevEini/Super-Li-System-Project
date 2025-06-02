package DTO.Suppliers;

import Utils.Suppliers.PaymentTerm;
import Utils.Suppliers.Day;
import java.util.List;

public record AgreementDTO(
        Integer         id,
        Integer         supplierId,
        PaymentTerm     paymentTerm,
        List<Day>       deliveryDays
) { }
