package PresentationLayer.Suppliers;

import Utils.Suppliers.Day;
import Utils.Suppliers.PaymentTerm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class AgreementPL {
    private int agreementId;
    private int supplierId;
    private PaymentTerm paymentTerm;
    private List<Day> deliveryDays;
    private List<ItemPL> items;

    public AgreementPL(int agreementId, int supplierId, PaymentTerm paymentTerm, List<Day> deliveryDays) {
        this.agreementId = agreementId;
        this.supplierId = supplierId;
        this.paymentTerm = paymentTerm;
        this.deliveryDays = deliveryDays;
        this.items = new ArrayList<>();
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

    public int getAgreementId(){
        return agreementId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Agreement ID: ").append(agreementId).append("\n")
                .append("Supplier ID: ").append(supplierId).append("\n")
                .append("Payment Term: ").append(paymentTerm).append("\n");

        sb.append("Delivery Days: ");
        if (deliveryDays == null || deliveryDays.isEmpty()) {
            sb.append("None\n");
        } else {
            for (Day day : deliveryDays) {
                sb.append(day.name()).append(" ");
            }
            sb.append("\n");
        }
        System.out.println(items.size());
        sb.append("Items:\n");
        if (items == null || items.isEmpty()) {
            sb.append("  None\n");
        } else {
            for (ItemPL item : items) {
                sb.append("  ").append(item.toString()).append("\n");
            }
        }

        return sb.toString();
    }


    public Collection<ItemPL> getItems() {
        return items;
    }
}