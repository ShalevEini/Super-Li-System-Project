package DomainLayer.ShipmentsBL;

import DataAccessLayer.Transport.SiteDAO;
import PresentationLayer.ShipmentsPL.SiteModel;

public class SiteBL {
    private String address;
    private String phoneNumber;
    private String contactPerson;
    private SiteDAO siteDAO;


    public SiteBL(String address, String phoneNumber, String contactPerson) {
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.contactPerson = contactPerson;
        this.siteDAO = new SiteDAO(address, phoneNumber, contactPerson);
        try {
            siteDAO.persist();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    public SiteBL(SiteDAO siteDAO) {
        this.siteDAO = siteDAO;
        this.address = siteDAO.getAddress();
        this.phoneNumber = siteDAO.getPhoneNumber();
        this.contactPerson = siteDAO.getContactPerson();
        siteDAO.persistAfterLoad();
    }

    public SiteBL(SiteModel site) {
        this.address = site.getAddress();
        this.phoneNumber = site.getPhoneNumber();
        this.contactPerson = site.getContactPerson();
    }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
}
