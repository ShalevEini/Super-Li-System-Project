package Ui.ViewModel.ShipmentManagerScreenViewModel;

import General.LicenseType;
import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.TransportMoulde.ItemModel;
import PresentationLayer.TransportMoulde.SiteModel;
import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.WorkerModel;

import java.util.List;

public class AddItemTruckSiteScreenViewModel {
    private BackendControllerTransport controllerTransport;
    public AddItemTruckSiteScreenViewModel(){
        controllerTransport=BackendControllerTransport.getInstance();
    }
    public TruckModel addTruck(String licensePlate, String model, double maxWeight, List<LicenseType> licensesRequired, double truckWeight){
        try {
            TruckModel truckModel= controllerTransport.addTruck(licensePlate,model,maxWeight,licensesRequired,truckWeight);
            return truckModel;
        }catch (Exception e){
            return null;
        }
    }
    public TruckModel removeTruck(String licensePlate){
        try {
            TruckModel truckModel= controllerTransport.removeTruck(licensePlate);
            return truckModel;
        }catch (Exception e){
            return null;
        }
    }
    public ItemModel addItem(String name, double weight){
        try {
            ItemModel itemModel=controllerTransport.addItem(name, weight);
            return itemModel;
        }catch (Exception e){
            return null;
        }
    }
    public ItemModel removeItem(String name){
        try {
            ItemModel itemModel=controllerTransport.removeItem(name);
            return itemModel;
        }catch (Exception e){
            return null;
        }
    }
    public SiteModel addSite(String address,String phoneNumber,String contactPerson){
        try {
            SiteModel siteModel=controllerTransport.addSite(address, phoneNumber, contactPerson);
            return siteModel;
        }catch (Exception e){
            return null;
        }
    }
    public SiteModel removeSite(String address){
        try {
            SiteModel siteModel=controllerTransport.removeSite(address);
            return siteModel;
        }catch (Exception e){
            return null;
        }
    }
    public List<ItemModel> getAllItems(){
        try {
            List<ItemModel> itemModels=controllerTransport.getAllItems();
            return itemModels;
        }catch (Exception e){
            return null;
        }
    }
    public List<SiteModel> getAllTheSites(){
        try {
            return controllerTransport.getAllSites();
        }catch (Exception e){
            return null;
        }
    }
    public List<TruckModel> getAllTrucks(){
        try {
            return controllerTransport.getAllTruck();
        }catch (Exception e){
            return null;
        }
    }
    public List<WorkerModel> getAllDriver(){
        try {
            return BackendController.getInstance().getAllDriver();
        }catch (Exception e){
            return null;
        }
    }
}
