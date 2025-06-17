package Ui.ViewModel.HRScreenViewModel;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.ShiftModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.ServiceFactory;
import Service.WorkerMoudle.Result;

import java.util.Date;
import java.util.List;

public class TryToAssignWorkerToShiftScreenViewModel {
    private String branch;
    private Date date;
    private ShiftBL.shiftType shiftType;
    private BackendController controller;
    private BackendControllerTransport controllerTransport;
    public TryToAssignWorkerToShiftScreenViewModel(Date date, ShiftBL.shiftType type, String branch){
        this.controller=BackendController.getInstance();
        this.controllerTransport=BackendControllerTransport.getInstance();
        this.branch=branch;
        this.date=date;
        this.shiftType=type;
    }

    public ShiftModel getShiftModel(){
        try {
            ShiftModel shiftModel=controller.ViewShiftHR(date, shiftType, branch);
            return shiftModel;
        }catch (Exception e){
            return  null;
        }
    }
    public List<WorkerModel> getAllTheWorkerWhoSubmitInlay(){
        try {
            List<WorkerModel> workerModels=controller.getAllthePosibleWorker(branch, date, shiftType);
            return  workerModels;
        }catch (Exception e){
            return  null;
        }
    }

    public List<WorkerModel> getAllTheWorkerWhoNotSubmitInlay(){
        try {
            List<WorkerModel> workerModels=controller.getAllTheWorkerOfTheBranchWhoDidnotSubmitInlay(branch, date, shiftType);
            return  workerModels;
        }catch (Exception e){
            return  null;
        }
    }
    public Result<WorkerModel> tryToAssignWorkerToShift(String id, String role){
        try{
            Result<WorkerModel> shiftModel=controller.tryToAssignWorkerToShift(id,role,date,shiftType,branch);
            return shiftModel;
        }catch (Exception e){
            return  null;
        }
    }
    public Result<Boolean> didWorkerAddInlay(String id){
        try {
            boolean inlay=controller.didWorkerAddInlay(id,date,branch,shiftType);
            return new Result<>(inlay);
        }catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<Boolean> isShiftMeetingCriteria(){
        try {
            boolean inlay=controller.isShiftMeetingCriteria(date,shiftType,branch);
            return new Result<>(inlay);
        }catch (Exception e){
            return  new Result<>(e.getMessage());
        }
    }
    public Result<Boolean> deleteWorkersOfShift(){
        try {
           boolean delete= controller.deleteWorkersOfShift(date,shiftType,branch);
           return new Result<>(delete);
        }catch (Exception e){
            return new Result<>(e.getMessage());
        }
    }
    public Result<Boolean> isSubmit(){
        try {
            boolean isSubmit= controller.isSubmit(date,shiftType,branch);
            return new Result<>(isSubmit);
        }catch (Exception e){
            return null;
        }
    }
    public WorkerModel removeWorkerFromShiftTrytoAssignWorker(String id){
        try{
            WorkerModel workerModel=controller.removeWorkerFromShiftTrytoAssignWorker(date, shiftType, branch,id);
            return workerModel;
        }catch (Exception e){
            return null;
        }
    }
    public WorkerModel removeWorkerFromShift(String id){
        try{
            Result<Boolean> canRemove=canRemove(id);
            if(canRemove.getErrorMessage()!=null){
                throw new RuntimeException(canRemove.getErrorMessage());
            }
            if(!canRemove.getData()){
                throw new RuntimeException("you can not remove this worker");
            }

            WorkerModel workerModel=controller.removeWorkerFromShift(date, shiftType, branch,id);

            return workerModel;
        }catch (Exception e){
            return null;
        }
    }
    public Result<Boolean> canRemove(String id){
        try {
            boolean canRemove= controllerTransport.canRemove(id,date,shiftType);
            return new Result<>(canRemove);
        }catch (Exception e){
            return null;
        }
    }


}
