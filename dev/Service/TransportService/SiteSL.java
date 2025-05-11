package Service.TransportService;

import DomainLayer.ShipmentsBL.SiteBL;
import PresentationLayer.ShipmentsPL.SiteModel;

public class SiteSL {
    private String address;
    private String phoneNumber;
    private String contactPerson;

    public SiteSL(String address, String phoneNumber, String contactPerson) {
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.contactPerson = contactPerson;
    }
    public SiteSL(SiteBL siteBL){
        this.address=siteBL.getAddress();
        this.contactPerson=siteBL.getContactPerson();
        this.phoneNumber= siteBL.getPhoneNumber();
    }



    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
}
