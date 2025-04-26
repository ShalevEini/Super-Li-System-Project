package Service;

import DomainLayer.ShipmentsBL.SiteBL;

public class SiteSL {
    private String address;
    private String phoneNumber;
    private String contactPerson;

    public SiteSL(SiteBL site) {
        this.address = site.getAddress();
        this.phoneNumber = site.getPhoneNumber();
        this.contactPerson = site.getContactPerson();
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
}
