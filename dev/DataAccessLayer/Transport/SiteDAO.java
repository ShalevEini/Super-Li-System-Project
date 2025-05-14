package DataAccessLayer.Transport;

import DomainLayer.ShipmentsBL.SiteBL;

public class SiteDAO {
    private String address;
    private String phoneNumber;
    private String contactPerson;

    private boolean isPersisted = false;
    private transient SiteController controller;

    public static final String CN_ADDRESS = "address";
    public static final String CN_PHONE_NUMBER = "phoneNumber";
    public static final String CN_CONTACT_PERSON = "contactPerson";

    public SiteDAO(SiteBL siteBL) {
        this.address = siteBL.getAddress();
        this.phoneNumber = siteBL.getPhoneNumber();
        this.contactPerson = siteBL.getContactPerson();
        this.controller = new SiteController();
    }

    public SiteDAO(String address, String phoneNumber, String contactPerson) {
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.contactPerson = contactPerson;
        this.controller = new SiteController();
    }

    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getContactPerson() { return contactPerson; }

    public void setPhoneNumber(String phoneNumber) throws Exception {
        this.phoneNumber = phoneNumber;
        if (isPersisted) {
            controller.updateSite(this);
        }
    }

    public void setContactPerson(String contactPerson) throws Exception {
        this.contactPerson = contactPerson;
        if (isPersisted) {
            controller.updateSite(this);
        }
    }

    public void persist() throws Exception {
//        if (isPersisted) {
//            System.out.println("Object with address " + address + " already persisted. Use setters to update.");
//            return;
//        }
        controller.addSite(this);
        this.isPersisted = true;
    }

    public void persistAfterLoad() {
        this.isPersisted = true;
    }

    public boolean isPersisted() {
        return isPersisted;
    }

    public SiteBL toDomainObject() {
        return new SiteBL(this.address, this.phoneNumber, this.contactPerson);
    }
}