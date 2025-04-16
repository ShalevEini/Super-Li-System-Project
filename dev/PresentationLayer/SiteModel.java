package PresentationLayer;

public class SiteModel {
    private String address;
    private String phoneNumber;
    private String contactName;

    public SiteModel(String address, String phoneNumber, String contactName) {
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.contactName = contactName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getContactName() {
        return contactName;
    }

    public String toString() {
        return "Site [Address: " + address + ", Phone: " + phoneNumber +
                ", Contact: " + contactName + "]";
    }
}