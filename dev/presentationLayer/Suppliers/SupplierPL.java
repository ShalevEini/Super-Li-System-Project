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
    private DeliveryMethod deliveryMethod;
    private List<Agreement> agreements;
    private String phone;
    private  String email;
    public SupplierPL(int id, String name, String bankAccount, DeliveryMethod deliveryMethod) {
        this.id = id;
        this.name = name;
        this.bankAccount = bankAccount;
        this.deliveryMethod = deliveryMethod;
        this.agreements = new ArrayList<>();
    }

    public SupplierPL(SupplierSL supplier){
        this.id = supplier.getId();
        this.name = supplier.getName();
        this.bankAccount = supplier.getBankAccount();
        this.deliveryMethod = supplier.getDeliveryMethod();
        this.agreements = supplier.getAgreements();
        this.email=supplier.getEmail();
        this.phone=supplier.getPhone();

    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getBankAccount() { return bankAccount; }

    public void setBankAccount(String bankAccount) { this.bankAccount = bankAccount; }


    public DeliveryMethod getDeliveryMethod() { return deliveryMethod; }

    public List<Agreement> getAgreements() { return agreements; }

    @Override
    public String toString() {
        String result = "=== Supplier Details ===\n" +
                "Name: " + name + "\n" +
                "ID: " + id + "\n" +
                "Bank Account: " + bankAccount + "\n" +
                "Delivery Method: " + deliveryMethod + "\n"+
                "Phone: "+phone +"\n"+
                "Email: "+email +"\n";

                result += "Agreements:\n";
        if (agreements.isEmpty()) {
            result += "  None\n";
        } else {
            for (Agreement agreement : agreements) {
                result += agreement.toString() + "\n";
            }
        }

        return result;
    }

    public String SupplierDetails(){
        String result = "=== Supplier Details ===\n" +
                "Name: " + name + "\n" +
                "ID: " + id + "\n" +
                "Bank Account: " + bankAccount + "\n" +
                "Phone: "+phone +"\n"+
                "Email: "+email +"\n"+
                "Delivery Method: " + deliveryMethod + "\n";
return  result;
    }

}
