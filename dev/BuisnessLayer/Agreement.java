package BuisnessLayer;

import Utils.Day;
import Utils.PaymentTerm;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Agreement {
    private PaymentTerm paymentTerm;
    private List<Day> deliveryDays;
    private Map<Integer, ItemBL> itemAgreements; //???????????

    public Agreement(PaymentTerm paymentTerm, List<Day> deliveryDays) {
        this.paymentTerm = paymentTerm;
        this.deliveryDays = deliveryDays;
        this.itemAgreements = new HashMap<>();
    }

    public void addItemAgreement(ItemBL item) {
        itemAgreements.put(item.getItemId(), item);
    }

    public List<Day> getDeliveryDays() {
        return deliveryDays;
    }
    public void addDeliveryDays(Day day) {
        deliveryDays.add(day);
    }

    public PaymentTerm getPaymentTerm() {
        return paymentTerm;
    }

    public void setPaymentTerm(PaymentTerm paymentTerm) {
        this.paymentTerm = paymentTerm;
    }


}