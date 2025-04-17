package DomainLayer;

public class SiteBL {
    private String address;
    private int phoneNumber;
    private String contact;

    public SiteBL(String address, int phoneNumber, String contact) {
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.contact = contact;
    }

    // Getters and Setters
    public String getAddress() {
        return address;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public String getContact() {
        return contact;
    }
}