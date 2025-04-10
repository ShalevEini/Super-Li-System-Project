package BuisnessLayer;

import Utils.DeliveryMethod;

import java.util.ArrayList;
import java.util.List;

public class SupplierBL {
    private final int id;
    private String name;
    private String bankAccount;
    private List<SupplierContact> contacts;
    private Agreement agreement;
    private DeliveryMethod deliveryMethod;

    public SupplierBL(int id, String name, String bankAccount, DeliveryMethod deliveryMethod) {
        this.id = id;
        this.name = name;
        this.bankAccount = bankAccount;
        this.contacts = new ArrayList<>();
        this.deliveryMethod = deliveryMethod;

    }

    public void addContact(SupplierContact contact) {
        contacts.add(contact);
    }

    public void setAgreement(Agreement agreement) {
        this.agreement = agreement;
    }

    public int getId() {
        return id;
    }

    public DeliveryMethod getDeliveryMethod() {
        return deliveryMethod;
    }

    public Agreement getAgreement() {
        return agreement;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public List<SupplierContact> getContacts() {
        return contacts;
    }

    public String getName() {
        return name;
    }

}
