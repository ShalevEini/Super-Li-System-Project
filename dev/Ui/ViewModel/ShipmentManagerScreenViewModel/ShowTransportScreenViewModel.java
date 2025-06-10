package Ui.ViewModel.ShipmentManagerScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.TransportMoulde.TransportModel;
import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.WorkerModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ShowTransportScreenViewModel {
    private BackendControllerTransport controllerTransport;
    public ShowTransportScreenViewModel(){
        controllerTransport=BackendControllerTransport.getInstance();
    }
    public List<TransportModel> getAllTheComplitedTransports(){
        try {
            List<TransportModel> transportModels=controllerTransport.getTransportMap();
            List<TransportModel> transportModels1=new ArrayList<>();
            for(TransportModel transportModel:transportModels){
                if(transportModel.getDateTime().isBefore(LocalDateTime.now())){
                    transportModels1.add(transportModel);
                }
            }
            return transportModels1;
        }catch (Exception e){
            return null;
        }
    }
    public List<TransportModel> getAllTheFutureTransports(){
        try {
            List<TransportModel> transportModels=controllerTransport.getTransportMap();
            List<TransportModel> transportModels1=new ArrayList<>();
            for(TransportModel transportModel:transportModels){
                if(transportModel.getDateTime().isAfter(LocalDateTime.now())){
                    transportModels1.add(transportModel);
                }
            }
            return transportModels1;
        }catch (Exception e){
            return null;
        }
    }
    public TransportModel getTransport(LocalDateTime date, ShiftBL.shiftType shiftType,String driver,String truck){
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
