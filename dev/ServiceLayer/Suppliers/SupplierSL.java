package ServiceLayer.Suppliers;

import BuisnessLayer.Suppliers.Agreement;
import BuisnessLayer.Suppliers.SupplierBL;
import BuisnessLayer.Suppliers.SupplierContact;
import Utils.Suppliers.DeliveryMethod;

import java.util.ArrayList;
import java.util.List;

public class SupplierSL {
    private final int id;
    private String name;
    private String bankAccount;
    private List<SupplierContact> contacts;
    private DeliveryMethod deliveryMethod;
    private List<Agreement> agreements;
    private String phone;
    private String email;
    public SupplierSL(int id, String name, String bankAccount, DeliveryMethod deliveryMethod) {
        this.id = id;
        this.name = name;
        this.bankAccount = bankAccount;
        this.contacts = new ArrayList<>();
        this.deliveryMethod = deliveryMethod;
        this.agreements = new ArrayList<>();
    }

    public SupplierSL(SupplierBL s){
        this.id = s.getId();
        this.name = s.getName();
        this.bankAccount = s.getBankAccount();
        this.deliveryMethod = s.getDeliveryMethod();
        this.agreements = s.getAgreements();
        this.email=s.getEmail();
        this.phone=s.getPhone();
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getBankAccount() { return bankAccount; }

    public void setBankAccount(String bankAccount) { this.bankAccount = bankAccount; }

    public List<SupplierContact> getContacts() { return contacts; }

    public DeliveryMethod getDeliveryMethod() { return deliveryMethod; }

    public List<Agreement> getAgreements() { return agreements; }
    public String getPhone(){
        return  phone;
    }
    public String getEmail(){
        return  email;
    }
}
