package PresentationLayer.Suppliers;

import BuisnessLayer.Suppliers.Agreement;
import BuisnessLayer.Suppliers.SupplierContact;
import ServiceLayer.Suppliers.SupplierSL;
import Utils.Suppliers.DeliveryMethod;

import java.util.ArrayList;
import java.util.List;

public class SupplierPL {
    private final int id;
    private String name;
    private String bankAccount;
    private List<SupplierContact> contacts;
    private DeliveryMethod deliveryMethod;
    private List<Agreement> agreements;

    public SupplierPL(int id, String name, String bankAccount, DeliveryMethod deliveryMethod) {
        this.id = id;
        this.name = name;
        this.bankAccount = bankAccount;
        this.contacts = new ArrayList<>();
        this.deliveryMethod = deliveryMethod;
        this.agreements = new ArrayList<>();
    }

    public SupplierPL(SupplierSL supplier){
        this.id = supplier.getId();
        this.name = supplier.getName();
        this.bankAccount = supplier.getBankAccount();
        this.contacts = supplier.getContacts();
        this.deliveryMethod = supplier.getDeliveryMethod();
        this.agreements = supplier.getAgreements();
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getBankAccount() { return bankAccount; }

    public void setBankAccount(String bankAccount) { this.bankAccount = bankAccount; }

    public List<SupplierContact> getContacts() { return contacts; }

    public DeliveryMethod getDeliveryMethod() { return deliveryMethod; }

    public List<Agreement> getAgreements() { return agreements; }

    @Override
    public String toString() {
        return "Supplier: " + name +
                "\n  ID: " + id +
                "\n  Bank Account: " + bankAccount +
                "\n  Delivery Method: " + deliveryMethod +
                "\n  Contacts: " + (contacts.isEmpty() ? "None" : contacts.size() + " contact(s)") +
                "\n  Agreements: " + (agreements.isEmpty() ? "None" : agreements.size());
    }
}
