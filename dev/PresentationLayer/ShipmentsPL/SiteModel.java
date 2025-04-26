package PresentationLayer.ShipmentsPL;

import Service.SiteSL;

public class SiteModel {
    private String address;
    private String phoneNumber;
    private String contactPerson;

    public SiteModel(SiteSL site) {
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

    public String toString() {
        return address + ", " + contactPerson + " (" + phoneNumber + ")";
    }
}
