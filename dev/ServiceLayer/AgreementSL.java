package ServiceLayer;

import Utils.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgreementSL {
    private PaymentTerm paymentTerm;
    private List<Day> deliveryDays;
    private Map<Integer, ItemSL> itemAgreements; // key: itemId

    public AgreementSL(PaymentTerm paymentTerm, List<Day> deliveryDays) {
        this.paymentTerm = paymentTerm;
        this.deliveryDays = deliveryDays;
        this.itemAgreements = new HashMap<>();
    }

    public void addItemAgreement(ItemSL item) {
        itemAgreements.put(item.getItemId(), item);
    }

    public PaymentTerm getPaymentTerm() {
        return paymentTerm;
    }

    public List<Day> getDeliveryDays() {
        return deliveryDays;
    }

    public Map<Integer, ItemSL> getItemAgreements() {
        return itemAgreements;
    }



}

