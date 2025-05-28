package PresentationLayer.TransportMoulde;


import Service.TransportMoudle.SiteSL;

public class SiteModel {
    private String address;
    private String phoneNumber;
    private String contactPerson;

    public SiteModel(String address, String phoneNumber, String contactPerson) {
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.contactPerson = contactPerson;
    }
    public SiteModel(SiteSL siteSL){
        this.address = siteSL.getAddress();
        this.phoneNumber = siteSL.getPhoneNumber();
        this.contactPerson = siteSL.getContactPerson();
    }

    public String getAddress() {
        return address;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getContactPerson() {
        return contactPerson;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Site Information:\n");
        sb.append("  Address       : ").append(address).append("\n");
        sb.append("  Contact Person: ").append(contactPerson).append("\n");
        sb.append("  Phone Number  : ").append(phoneNumber).append("\n");
        return sb.toString();
    }

}
