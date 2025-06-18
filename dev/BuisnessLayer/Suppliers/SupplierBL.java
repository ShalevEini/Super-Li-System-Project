package BuisnessLayer.Suppliers;

import DTO.Suppliers.SupplierDTO;
import Utils.Suppliers.DeliveryMethod;

import java.util.ArrayList;
import java.util.List;

public class SupplierBL {
    private final int id;
    private String name;
    private String bankAccount;
//    private List<SupplierContact> contacts;
    private List<Agreement> agreements;
    private DeliveryMethod deliveryMethod;
    private String email;
    private String phone;
    public SupplierBL(int id, String name, String bankAccount, DeliveryMethod deliveryMethod, String email, String phone) {
        this.id = id;
        this.name = name;
        this.bankAccount = bankAccount;
//        this.contacts = new ArrayList<>();
        this.agreements = new ArrayList<>();
        this.deliveryMethod = deliveryMethod;
        this.email=email;
        this.phone=phone;
    }

    public void addContact(SupplierContact contact) {

    }

    public void addAgreement(Agreement agreement) {
        agreements.add(agreement);
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public String getBankAccount() { return bankAccount; }

//    public List<SupplierContact> getContacts() { return contacts; }

    public DeliveryMethod getDeliveryMethod() { return deliveryMethod; }
    public String getEmail(){
        return  email;
    }
    public String getPhone(){
        return  phone;
    }

    public void setDeliveryMethod(DeliveryMethod deliveryMethod) { this.deliveryMethod = deliveryMethod; }

    public Agreement getAgrreement(int id){
        for (Agreement agreement : agreements) {
            if (agreement.getAgreementId() == id) {
                return agreement;
            }
        }
        return null;
    }
    public boolean getAgreement(int id){
        System.out.println(id);
        System.out.println(agreements.size());
        for (Agreement agreement : agreements) {
            System.out.println(agreement.getAgreementId());
            if (agreement.getAgreementId() == id) {
                return false;
            }
        }
        return true;
    }

    public List<Agreement> getAgreements() { return agreements; }

    public SupplierDTO toDTO() {
        return new SupplierDTO(id, name, bankAccount, deliveryMethod,phone,email);
    }

    public SupplierBL(SupplierDTO d) {
        this.id             = d.id();
        this.name           = d.name();
        this.bankAccount    = d.bankAccount();
        this.deliveryMethod = d.deliveryMethod();
        this.agreements      = new ArrayList<>();
        this.phone=d.phone();
        this.email=d.email();
    }
}
