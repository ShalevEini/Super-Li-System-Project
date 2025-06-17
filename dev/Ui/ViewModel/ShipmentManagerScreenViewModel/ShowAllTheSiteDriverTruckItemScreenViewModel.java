package Ui.ViewModel.ShipmentManagerScreenViewModel;

import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.TransportMoulde.ItemModel;
import PresentationLayer.TransportMoulde.SiteModel;
import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.WorkerModel;

import java.util.List;

public class ShowAllTheSiteDriverTruckItemScreenViewModel {
    private BackendControllerTransport controllerTransport;
    private BackendController controller;
    public ShowAllTheSiteDriverTruckItemScreenViewModel(){
        controllerTransport=BackendControllerTransport.getInstance();
        controller=BackendController.getInstance();
    }
    public List<ItemModel> getAllTheItems(){
        try {
            return controllerTransport.getAllItems();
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
            return controller.getAllDriver();
        }catch (Exception e){
            return null;
        }
    }
}
