package Service;

import DomainLayer.BranchFacade;
import DomainLayer.RoleFacade;
import DomainLayer.WorkerFacade;

public class ServiceFactory {
    WorkerService workerService;
    public ServiceFactory() {
        BranchFacade branchFacade = new BranchFacade();
        RoleFacade roleFacade = new RoleFacade();
        this.workerService=new WorkerService(roleFacade,branchFacade);
    }
    public WorkerService getWorkerService() {
        return workerService;
    }
}
