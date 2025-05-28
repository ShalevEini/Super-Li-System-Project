package Service;

import DomainLayer.Branch.BranchFacade;
import DomainLayer.Role.RoleFacade;
import DomainLayer.Shift.ShiftFacade;
import DomainLayer.Item.ItemFacade;
import DomainLayer.Site.SiteFacade;
import DomainLayer.Transport.TransportFacade;
import DomainLayer.Truck.TruckFacade;
import DomainLayer.Worker.WorkerFacade;
import Service.TransportMoudle.ItemService;
import Service.TransportMoudle.SiteService;
import Service.TransportMoudle.TransportService;
import Service.TransportMoudle.TruckService;
import Service.WorkerMoudle.ShiftService;
import Service.WorkerMoudle.WorkerService;

public class ServiceFactory {
    WorkerService workerService;
    ShiftService shiftService;
    TransportService transportService;
    TruckService truckService;
    SiteService siteService;
    ItemService itemService;
    public ServiceFactory() {
        BranchFacade branchFacade = new BranchFacade();
        RoleFacade roleFacade = new RoleFacade();
        WorkerFacade workerFacade = new WorkerFacade(branchFacade, roleFacade);
        this.workerService=new WorkerService(workerFacade);
        workerFacade.LoadDefult();
        ShiftFacade shiftFacade = new ShiftFacade(workerFacade,roleFacade,branchFacade);
        this.shiftService = new ShiftService(shiftFacade);
//        LoadData();

        ////==== part2
        SiteFacade siteFacade=new SiteFacade();
        TruckFacade truckFacade=new TruckFacade();
        ItemFacade itemFacade=new ItemFacade();
        TransportFacade TransportFacade=new TransportFacade(shiftFacade,truckFacade,itemFacade,siteFacade,workerFacade,branchFacade);
        this.itemService=new ItemService(itemFacade);
        this.siteService=new SiteService(siteFacade);
        this.truckService=new TruckService(truckFacade);
        this.transportService=new TransportService(TransportFacade);
//        LoadData();
    }
    public WorkerService getWorkerService() {
        return workerService;
    }
    public ShiftService getShiftService(){
        return shiftService;
    }
    public SiteService getSiteService(){return  siteService;}
    public TruckService getTruckService(){return  truckService;}
    public TransportService getTransportService(){return  transportService;}
    public ItemService getItemService(){return  itemService;}
    public void LoadDefultData(){
        workerService.LoadDefultData();
    }
    public void LoadData(){
        this.workerService.LoadData();
        this.shiftService.LoadData();
        this.transportService.LoadData();
    }
    public void CreateData(){
        shiftService.CreateExapmle();
    }
}
