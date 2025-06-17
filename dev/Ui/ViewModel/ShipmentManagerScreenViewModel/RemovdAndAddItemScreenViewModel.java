package Ui.ViewModel.ShipmentManagerScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.*;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.WorkerModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class RemovdAndAddItemScreenViewModel {
    private BackendControllerTransport controllerTransport;
    private BackendController controller;
    public RemovdAndAddItemScreenViewModel(){
        controllerTransport=BackendControllerTransport.getInstance();
        controller=BackendController.getInstance();
    }
    public List<BranchModel> LegalBranches(Date date, ShiftBL.shiftType type){
        try {
            List<BranchModel> branchModels=controllerTransport.LegalBranches(date,type);
            return branchModels;
        }catch (Exception e){
            return null;
        }
    }
    public List<BranchModel> legalBranches(LocalDateTime date, ShiftBL.shiftType shiftType, String driver, String truck){
        try {
            TransportModel transportModel=getTransport(date, shiftType, driver, truck);
            return transportModel.getBranches();
        }catch (Exception e){
            return null;
        }
    }
    public TransportModel getTransport(LocalDateTime date, ShiftBL.shiftType shiftType, String driver, String truck){
        try {
            TransportModel transportModel=controllerTransport.findTransport(driver,date,truck,shiftType);
            return transportModel;
        }catch (Exception e){
            return null;
        }
    }
    public TransportModel addItemToTransport(Integer num,String Product,String workerId,String Branch
            ,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type){
        try {
            TransportModel transportModel=controllerTransport.addTransportItem(num, Product, workerId, Branch, localDateTime, truckLicensePlate, type);
            return transportModel;
        }catch (Exception e){
            return  null;
        }
    }
    public TransportModel removeItemFromTransport(Integer num,String Product,String workerId,String Branch
            ,LocalDateTime localDateTime,String truckLicensePlate,ShiftBL.shiftType type){
        try {
            TransportModel transportModel=controllerTransport.removeTransportItem(num, Product, workerId, Branch, localDateTime, truckLicensePlate, type);
            return transportModel;
        }catch (Exception e){
            return  null;
        }
    }
    public List<ItemModel> getAllTheLegalItems(LocalDateTime date, ShiftBL.shiftType shiftType, String driver, String truck,String branch){
        try {
            TransportModel transportModel=getTransport(date,shiftType,driver,truck);
            TransportDocumentModel transportdocumentmodel=transportModel.getDestination(branch);
            Map<ItemModel,Integer> items=transportdocumentmodel.getItems();
            List<ItemModel> itemModels1=new ArrayList<>();
            for(Map.Entry<ItemModel,Integer> entry:items.entrySet()){
                itemModels1.add(entry.getKey());
            }
            return itemModels1;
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
