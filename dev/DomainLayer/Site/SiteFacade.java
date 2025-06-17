package DomainLayer.Site;

import DTO.SiteDTO;
import DomainLayer.RepositoryImp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SiteFacade {
    private Map<String, SiteBL> site=new HashMap<>();
    public SiteFacade(){
//        LoadData();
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
            RepositoryImp.getInstance().deleteSite(address);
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
        List<SiteDTO> List=RepositoryImp.getInstance().getAllSites();
        for (SiteDTO siteDAO :List){
            SiteBL siteBL=new SiteBL(siteDAO);
            site.put(siteBL.getAddress(),siteBL);
        }
    }

    public List<SiteBL> getAllSites(){
        return new ArrayList<>(site.values());
    }
    public  void DeleteAllTheData(){
        RepositoryImp.getInstance().deleteAllDataSite();
        site=new HashMap<>();
    }
    public void CreateData(){
        addSite("1","1","1");
        addSite("2","2","2");
        addSite("3","3","5");
        addSite("4","4","5");
        addSite("5","5","5");
        addSite("6","6","6");

    }

}
