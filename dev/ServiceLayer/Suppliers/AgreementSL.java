package ServiceLayer.Suppliers;

import Utils.Suppliers.Day;
import Utils.Suppliers.PaymentTerm;

import java.util.ArrayList;
import java.util.List;

public class AgreementSL {
    private int agreementId;
    private int supplierId;
    private PaymentTerm paymentTerm;
    private List<Day> deliveryDays;
    private List<ItemSL> items;

    public AgreementSL(int agreementId, int supplierId, PaymentTerm paymentTerm, List<Day> deliveryDays) {
        this.agreementId = agreementId;
        this.supplierId = supplierId;
        this.paymentTerm = paymentTerm;
        this.deliveryDays = deliveryDays;
        this.items = new ArrayList<>();
    }

    public void addDiscount(int supplierId, int catalogNumber, int quantity, double discountPercentage){
        for (ItemSL item : items){
            if (item.getSupplierCatalogNumber() == catalogNumber)
                item.addDiscount(quantity, discountPercentage);
        }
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

        return sb.toString();
    }
}
