package PresentationLayer.ShipmentsPL;

import DomainLayer.ShipmentsBL.TruckBL;
import General.LicenseType;
import Service.Result;
import Service.ServiceFactory;
import Service.TransportService.ItemSL;
import Service.TransportService.SiteSL;
import Service.TransportService.TruckSL;

import java.util.List;

public class BackendControllerTransport {
    private ServiceFactory serviceFactory;
    public  BackendControllerTransport(ServiceFactory serviceFactory){
        this.serviceFactory=serviceFactory;
    }
    public TruckModel addTruck(String licensePlate, String model, double maxWeight, List<LicenseType> licensesRequired ){
        Result<TruckSL> truckBLResult=serviceFactory.getTruckService().addTruck(licensePlate,model,maxWeight,licensesRequired);
        if(truckBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(truckBLResult.getErrorMessage());
        }
        return new TruckModel(truckBLResult.getData());
    }
    public TruckModel removeTruck(String licensePlate){
        Result<TruckSL> truckBLResult=serviceFactory.getTruckService().removeTruck(licensePlate);
        if(truckBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(truckBLResult.getErrorMessage());
        }
        return new TruckModel(truckBLResult.getData());
    }
    public TruckModel getTruck(String licensePlate){
        Result<TruckSL> truckBLResult=serviceFactory.getTruckService().getTruck(licensePlate);
        if(truckBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(truckBLResult.getErrorMessage());
        }
        return new TruckModel(truckBLResult.getData());
    }
    public  SiteModel addSite(String address,String phoneNumber,String contactPerson){
        Result<SiteSL> SiteBLResult=serviceFactory.getSiteService().addSite(address,phoneNumber,contactPerson);
        if(SiteBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(SiteBLResult.getErrorMessage());
        }
        return new SiteModel(SiteBLResult.getData());
    }
    public  SiteModel removeSite(String address){
        Result<SiteSL> SiteBLResult=serviceFactory.getSiteService().removeSite(address);
        if(SiteBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(SiteBLResult.getErrorMessage());
        }
        return new SiteModel(SiteBLResult.getData());
    }
    public  SiteModel getSite(String address){
        Result<SiteSL> SiteBLResult=serviceFactory.getSiteService().getSite(address);
        if(SiteBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(SiteBLResult.getErrorMessage());
        }
        return new SiteModel(SiteBLResult.getData());
    }
    public  ItemModel addItem(String name,double weight){
        Result<ItemSL> ItemBLResult=serviceFactory.getItemService().addItem(name,weight);
        if(ItemBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(ItemBLResult.getErrorMessage());
        }
        return new ItemModel(ItemBLResult.getData());
    }
    public  ItemModel removeItem(String name){
        Result<ItemSL> ItemBLResult=serviceFactory.getItemService().removeItem(name);
        if(ItemBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(ItemBLResult.getErrorMessage());
        }
        return new ItemModel(ItemBLResult.getData());
    }
    public  ItemModel getItem(String name){
        Result<ItemSL> ItemBLResult=serviceFactory.getItemService().getItem(name);
        if(ItemBLResult.getErrorMessage()!=null){
            throw  new RuntimeException(ItemBLResult.getErrorMessage());
        }
        return new ItemModel(ItemBLResult.getData());
    }



}
