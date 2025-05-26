package DTO;

import Utils.PaymentTerm;
import Utils.Day;
import java.util.List;

public record AgreementDTO(
        Integer         id,
        Integer         supplierId,
        PaymentTerm     paymentTerm,
        List<Day>       deliveryDays
) { }
