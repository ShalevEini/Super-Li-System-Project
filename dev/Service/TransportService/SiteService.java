package Service.TransportService;

import DomainLayer.ShipmentsBL.ItemBL;
import DomainLayer.ShipmentsBL.ItemFacade;
import DomainLayer.ShipmentsBL.SiteBL;
import DomainLayer.ShipmentsBL.SiteFacade;
import Service.Result;

public class SiteService {
    private SiteFacade siteFacade;
    public  SiteService(SiteFacade siteFacade){
        this.siteFacade=siteFacade;
    }
    public Result<SiteSL> addSite(String address,String phoneNumber,String contactPerson){
        try {
            SiteBL siteBL=siteFacade.addSite(address,phoneNumber,contactPerson);
            SiteSL siteSL=new SiteSL(siteBL);
            return new Result<>(siteSL);
        }catch (Exception e){
            Result<SiteSL> result=new Result<>(e.getMessage());
            return  result;
        }
    }
    public Result<SiteSL> removeSite(String address){
        try {
            SiteBL siteBL=siteFacade.removeSite(address);
            SiteSL siteSL=new SiteSL(siteBL);
            return new Result<>(siteSL);
        }catch (Exception e){
            Result<SiteSL> result=new Result<>(e.getMessage());
            return  result;
        }
    }
    public Result<SiteSL> getSite(String address){
        try {
            SiteBL siteBL=siteFacade.getSite(address);
            SiteSL siteSL=new SiteSL(siteBL);
            return new Result<>(siteSL);
        }catch (Exception e){
            Result<SiteSL> result=new Result<>(e.getMessage());
            return  result;
        }
    }

}
