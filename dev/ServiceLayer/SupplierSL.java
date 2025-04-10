package ServiceLayer;

import BuisnessLayer.SupplierBL;
import Utils.DeliveryMethod;
import BuisnessLayer.SupplierContact;

import java.util.ArrayList;
import java.util.List;

public class SupplierSL {
    private final int id; // Company Registration Number
    private String name;
    private String bankAccount;
    private List<SupplierContact> contacts;
    private DeliveryMethod deliveryMethod;


    public SupplierSL(int id, String name, String bankAccount, DeliveryMethod deliveryMethod) {
        this.id = id;
        this.name = name;
        this.bankAccount = bankAccount;
        this.contacts = new ArrayList<>();
        this.deliveryMethod = deliveryMethod;
    }

    public SupplierSL(SupplierBL s){
        this.id = s.getId();
        this.name = s.getName();
        this.bankAccount = s.getBankAccount();
        this.contacts = s.getContacts();
        this.deliveryMethod = s.getDeliveryMethod();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public List<SupplierContact> getContacts() {
        return contacts;
    }

    public DeliveryMethod getDeliveryMethod() {
        return deliveryMethod;
    }
}
