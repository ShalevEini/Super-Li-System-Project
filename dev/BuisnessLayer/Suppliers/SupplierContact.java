package BuisnessLayer.Suppliers;

import DTO.Suppliers.SupplierContactDTO;

public class SupplierContact {
    private String fullName;
    private String email;
    private String phoneNumber;

    public SupplierContact(String fullName, String email, String phoneNumber) {
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public SupplierContact(SupplierContactDTO contactDTO) {
        this.fullName = contactDTO.name();
        this.email = contactDTO.email();
        this.phoneNumber = contactDTO.phone();
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

}
