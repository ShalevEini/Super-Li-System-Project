package DomainLayer.ShipmentsBL;

import java.util.HashMap;
import java.util.Map;

public class SiteFacade {
    private Map<String, SiteBL> site=new HashMap<>();
    public SiteFacade(){}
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
        SiteBL siteBL=site.remove(address);
        return siteBL;
    }
}
