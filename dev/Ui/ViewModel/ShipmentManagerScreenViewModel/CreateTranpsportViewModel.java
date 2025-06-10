package Ui.ViewModel.ShipmentManagerScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.*;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.ServiceFactory;
import Service.WorkerMoudle.Result;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class CreateTranpsportViewModel {
    private BackendControllerTransport controllerTransport;
    private BackendController controller;
    private Date date;
    private ShiftBL.shiftType shiftType;
    public CreateTranpsportViewModel(Date date,ShiftBL.shiftType shiftType){
        this.date=date;
        this.shiftType=shiftType;
        this.controller=BackendController.getInstance();
        this.controllerTransport=BackendControllerTransport.getInstance();
    }
    public List<BranchModel> LegalBranches(){
        try {
            List<BranchModel> branchModels=controllerTransport.LegalBranches(date,shiftType);
            return branchModels;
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
    public List<TruckModel> getAvailableTruck(Map<String, Map<String,Integer>> products){
        try {
            LocalDateTime localDateTime = date.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();

            List<TruckModel> truckModels=controllerTransport.getAvailableTruck(localDateTime,shiftType,products);
            return truckModels;
        }catch (Exception e){
            return null;
        }
    }
    public List<WorkerModel> getAvailableWorker(List<String> branches,String Truck){
        try {
            LocalDateTime localDateTime = date.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();
            List<WorkerModel> list=new ArrayList<>();
            for(String branch:branches){
                List<WorkerModel>l =controllerTransport.getAvailableWorker(branch,localDateTime,shiftType,Truck);
                list.addAll(l);
            }
            return list;
        }catch (Exception e){
            return null;
        }
    }
    public List<SiteModel> LegalSite(){
        try {
            List<SiteModel> siteModels=controllerTransport.LegalSite(date,shiftType);
            return siteModels;
        }catch (Exception e){
            return  null;
        }
    }
    public Result<Boolean> isSite(String site){
        try {
            String b=null;
            b=controller.getBranchAddress(site);
            if(b==null){
                return new Result<>(false);
            }
            else {
                return new Result<>(true);
            }
        }
        catch (Exception e){
            return null;
        }
    }
    public String getBranchAddress(String site){
        try {
            String b=null;
            b=controller.getBranchAddress(site);
            return b;
        }
        catch (Exception e){
            return null;
        }
    }
    public TransportModel AddTransport(String truck,String drive,Map<String,Map<String,Integer>> products,String site){
        try {
            LocalDateTime localDateTime = date.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();
            TransportModel transportModel=controllerTransport.addTransport(shiftType,localDateTime,
                    truck,drive,products,site);
            return transportModel;
        }catch (Exception e){
            return  null;
        }
    }

}
