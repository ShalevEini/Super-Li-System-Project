package Ui.ViewModel.ShipmentManagerScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.TransportMoulde.TransportModel;
import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.WorkerModel;

import java.time.LocalDateTime;
import java.util.List;

public class RemoveTransportScreenViewModel {
    private BackendControllerTransport controllerTransport;
    public RemoveTransportScreenViewModel(){
        controllerTransport=BackendControllerTransport.getInstance();
    }
    public TransportModel removeTransport(LocalDateTime dateTime, ShiftBL.shiftType shiftType
    ,String driver,String Truck){
        try {
            TransportModel transportModel=controllerTransport.removeTransport(driver,dateTime,Truck,shiftType);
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
