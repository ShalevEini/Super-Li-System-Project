package Ui.ViewModel.ShipmentManagerScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.TransportMoulde.SiteModel;
import PresentationLayer.TransportMoulde.TransportModel;
import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.WorkerModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ChangeDriverAndTruckScreenViewModel {
    private BackendControllerTransport controllerTransport;
    private BackendController controller;
    public ChangeDriverAndTruckScreenViewModel(){
        controllerTransport=BackendControllerTransport.getInstance();
        controller=BackendController.getInstance();
    }
    public List<WorkerModel> getLegalDrivers(LocalDateTime dateTime, ShiftBL.shiftType shiftType,String previosDriver,String truck){
        try {
            TransportModel transportModel=getTransport(dateTime,shiftType,previosDriver,truck);
            List<BranchModel> branchModels = transportModel.getBranches();
            SiteModel siteModel=transportModel.getSource();
            String branch=controller.getBranchAddress(siteModel.getAddress());
            List<WorkerModel> workerModels=new ArrayList<>();
            boolean isSiteBranch=false;
            for(BranchModel branchModel:branchModels){
                if(branch!=null&&!branchModel.getBranchName().equals(branch)){
                    List<WorkerModel> workerModels1=controllerTransport.getAvailableWorker(branchModel.getBranchName(),dateTime,shiftType,truck);
                    workerModels.addAll(workerModels1);
                }else {
                    if(branch!=null){
                        isSiteBranch=true;

                    }
                }
            }
            if(isSiteBranch){
                List<WorkerModel> workerModels1=controllerTransport.getAvailableWorker(branch,dateTime,shiftType,truck);
                workerModels.addAll(workerModels1);

            }
            List<WorkerModel> workerModelList=new ArrayList<>();
            for(WorkerModel workerModel:workerModels){
                if (!workerModel.getId().equals(previosDriver)){
                    workerModelList.add(workerModel);
                }
            }
            return workerModelList;
        }catch (Exception e){
            return null;
        }
    }
    public List<TruckModel> getLegalTrucks(LocalDateTime dateTime, ShiftBL.shiftType shiftType,String previosTruck,String driver){
        try {
            TransportModel transportModel=getTransport(dateTime,shiftType,driver,previosTruck);
            List<TruckModel> legalTrucks=controllerTransport.getAvailableTruckWeight(dateTime,shiftType,transportModel.getShipmentWeight());
            List<TruckModel> truckModels=new ArrayList<>();
            for(TruckModel truckModel:legalTrucks){
                if(!truckModel.getLicensePlate().equals(previosTruck)&& controllerTransport.canDrive(driver,truckModel.getLicensePlate())){
                    truckModels.add(truckModel);
                }
            }
            return truckModels;
        }catch (Exception e){
            return null;
        }
    }

    public TransportModel changeDriver(String workerId, LocalDateTime localDateTime
            , String truckLicensePlate, ShiftBL.shiftType type,String newDriver){
        try {
            TransportModel transportModel=controllerTransport.changeDriver(workerId, localDateTime, truckLicensePlate, type, newDriver);
            return transportModel;
        }catch (Exception e){
            return null;
        }
    }
    public TransportModel changeTruck(String workerId, LocalDateTime localDateTime
            , String truckLicensePlate, ShiftBL.shiftType type,String newTruck){
        try {
            TransportModel transportModel=controllerTransport.changeTruck(workerId, localDateTime, truckLicensePlate, type, newTruck);
            return transportModel;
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
