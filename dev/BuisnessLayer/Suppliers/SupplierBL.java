package BuisnessLayer.Suppliers;

import DTO.Suppliers.SupplierDTO;
import Utils.Suppliers.DeliveryMethod;

import java.util.ArrayList;
import java.util.List;

public class SupplierBL {
    private final int id;
    private String name;
    private String bankAccount;
    private List<SupplierContact> contacts;
    private List<Agreement> agreements;
    private DeliveryMethod deliveryMethod;

    public SupplierBL(int id, String name, String bankAccount, DeliveryMethod deliveryMethod) {
        this.id = id;
        this.name = name;
        this.bankAccount = bankAccount;
        this.contacts = new ArrayList<>();
        this.agreements = new ArrayList<>();
        this.deliveryMethod = deliveryMethod;
    }

    public void addContact(SupplierContact contact) {
        contacts.add(contact);
    }

    public void addAgreement(Agreement agreement) {
        agreements.add(agreement);
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public String getBankAccount() { return bankAccount; }

    public List<SupplierContact> getContacts() { return contacts; }

    public DeliveryMethod getDeliveryMethod() { return deliveryMethod; }

    public void setDeliveryMethod(DeliveryMethod deliveryMethod) { this.deliveryMethod = deliveryMethod; }

    public Agreement getAgrreement(int id){
        for (Agreement agreement : agreements) {
            if (agreement.getAgreementId() == id) {
                return agreement;
            }
        }
        return null;
    }

    public List<Agreement> getAgreements() { return agreements; }

    public SupplierDTO toDTO() {
        return new SupplierDTO(id, name, bankAccount, deliveryMethod);
    }

    public SupplierBL(SupplierDTO d) {
        this.id             = d.id();
        this.name           = d.name();
        this.bankAccount    = d.bankAccount();
        this.deliveryMethod = d.deliveryMethod();
        this.contacts        = new ArrayList<>();
        this.agreements      = new ArrayList<>();
    }
}
