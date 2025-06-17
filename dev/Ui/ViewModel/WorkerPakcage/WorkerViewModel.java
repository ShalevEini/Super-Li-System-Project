package Ui.ViewModel.WorkerPakcage;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.TransportMoulde.TransportModel;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.ShiftModel;
import PresentationLayer.WorkerMoudle.WorkerModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class WorkerViewModel {
    private BackendController backendController=BackendController.getInstance();
    private BackendControllerTransport backendControllerTransport=BackendControllerTransport.getInstance();
    public WorkerViewModel() {

    }
    public List<TransportModel> getAllTheComplitedTransports(){
        try {
            List<TransportModel> transportModels=backendControllerTransport.getTransportMap();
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
            List<TransportModel> transportModels=backendControllerTransport.getTransportMap();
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
    public WorkerModel AddInlay(Date date, ShiftBL.shiftType whichShift, String id){
        try {
            WorkerModel workerModel=backendController.addInlay(date, whichShift, id);
            return workerModel;
        }catch (Exception e){
            return null;
        }
    }
    public ShiftModel ViewShift(String id, Date date,ShiftBL.shiftType type){
        try {
            return backendController.ViewShift(id, date, type);
        }catch (Exception e){
            return null;
        }
    }
    public List<WorkerModel> SeeWorkerDetails() {
        try {
            List<WorkerModel> workerModels=backendController.seeWorkersDetails();
            return workerModels;
        }catch (Exception e) {
            return null;
        }
    }
    public WorkerModel logout(String id){
        try {
            WorkerModel workerModel=backendController.logout(id);
            return workerModel;
        }catch (Exception e){
            return null;
        }
    }
}
