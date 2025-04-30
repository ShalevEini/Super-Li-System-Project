package Service;

import DomainLayer.BranchFacade;
import DomainLayer.RoleFacade;
import DomainLayer.ShiftFacade;
import DomainLayer.WorkerFacade;

public class ServiceFactory {
    WorkerService workerService;
    ShiftService shiftService;
    public ServiceFactory() {
        BranchFacade branchFacade = new BranchFacade();
        RoleFacade roleFacade = new RoleFacade();
        WorkerFacade workerFacade = new WorkerFacade(branchFacade, roleFacade);
        this.workerService=new WorkerService(workerFacade);
        ShiftFacade shiftFacade = new ShiftFacade(workerFacade,roleFacade,branchFacade);
        this.shiftService = new ShiftService(shiftFacade);
        LoadData();
    }
    public WorkerService getWorkerService() {
        return workerService;
    }
    public ShiftService getShiftService(){
        return shiftService;
    }
    public void LoadDefultData(){
        workerService.LoadDefultData();
    }
    public void LoadData(){
        this.workerService.LoadData();
    }
    public void CreateData(){
        shiftService.CreateExapmle();
    }
}
