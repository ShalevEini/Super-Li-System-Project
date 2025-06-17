package DomainLayer.Site;

import DTO.SiteDTO;
import DomainLayer.RepositoryImp;
import PresentationLayer.TransportMoulde.SiteModel;

public class SiteBL {
    private String address;
    private String phoneNumber;
    private String contactPerson;
    private boolean isPersist=false;

    public SiteBL(String address, String phoneNumber, String contactPerson) {
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.contactPerson = contactPerson;
        try {
            RepositoryImp.getInstance().addSite(new SiteDTO(address, phoneNumber, contactPerson));
            isPersist=true;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    public SiteBL(SiteDTO siteDTO){
        this.address=siteDTO.address();
        this.phoneNumber=siteDTO.phoneNumber();
        this.contactPerson=siteDTO.contactPerson();
        isPersist=true;
    }




    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
}
