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

    private static ServiceFactory instance;

    private final WorkerService workerService;
    private final ShiftService shiftService;
    private final TransportService transportService;
    private final TruckService truckService;
    private final SiteService siteService;
    private final ItemService itemService;
    private boolean isLoad=false;
    private ServiceFactory() {
        BranchFacade branchFacade = new BranchFacade();
        RoleFacade roleFacade = new RoleFacade();
        WorkerFacade workerFacade = new WorkerFacade(branchFacade, roleFacade);
        this.workerService = new WorkerService(workerFacade);
        workerFacade.LoadDefult();

        ShiftFacade shiftFacade = new ShiftFacade(workerFacade, roleFacade, branchFacade);
        this.shiftService = new ShiftService(shiftFacade);

        SiteFacade siteFacade = new SiteFacade();
        TruckFacade truckFacade = new TruckFacade();
        ItemFacade itemFacade = new ItemFacade();
        TransportFacade transportFacade = new TransportFacade(shiftFacade, truckFacade, itemFacade, siteFacade, workerFacade, branchFacade);

        this.itemService = new ItemService(itemFacade);
        this.siteService = new SiteService(siteFacade);
        this.truckService = new TruckService(truckFacade);
        this.transportService = new TransportService(transportFacade);
    }

    public static synchronized ServiceFactory getInstance() {
        if (instance == null) {
            instance = new ServiceFactory();
        }
        return instance;
    }


    public WorkerService getWorkerService() {
        return workerService;
    }

    public ShiftService getShiftService() {
        return shiftService;
    }

    public SiteService getSiteService() {
        return siteService;
    }

    public TruckService getTruckService() {
        return truckService;
    }

    public TransportService getTransportService() {
        return transportService;
    }

    public ItemService getItemService() {
        return itemService;
    }

    public void LoadDefultData() {
        workerService.LoadDefultData();
    }

    public void LoadData() {
        if(!isLoad){
            workerService.LoadData();
            shiftService.LoadData();
            transportService.LoadData();
            isLoad=true;
        }

    }

    public void CreateData() {
        shiftService.CreateExapmle();
    }
}
