package DomainLayer.ShipmentsBL;

import DataAccessLayer.Transport.SiteController;
import DataAccessLayer.Transport.SiteDAO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SiteFacade {
    private Map<String, SiteBL> site=new HashMap<>();
    private SiteController controller=new SiteController();
    public SiteFacade(){
        LoadData();
    }


    public SiteBL addSite(String address,String phoneNumber,String contactPerson){
        if(site.containsKey(address)){
            throw new IllegalArgumentException("Address is already in use");
        }
        SiteBL siteBL=new SiteBL(address,phoneNumber,contactPerson);
        site.put(address,siteBL);
        return siteBL;
    }
    public SiteBL getSite(String address){
        if(site.containsKey(address)){
            return site.get(address);
        }
        throw new IllegalArgumentException("Address is not in use");
    }
    public SiteBL removeSite(String address){
        if(!site.containsKey(address)){
            throw new IllegalArgumentException("Address is not in use");
        }
        try {
            controller.deleteSite(address);
        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }
        SiteBL siteBL=site.remove(address);
        return siteBL;
    }
    public List<SiteBL> getSite() {
        return new ArrayList<>(site.values());
    }
    public void LoadData(){
        List<SiteDAO> siteDAOList=controller.getAllSites();
        for (SiteDAO siteDAO:siteDAOList){
            SiteBL siteBL=new SiteBL(siteDAO);
            site.put(siteBL.getAddress(),siteBL);
        }
    }
}
