package Ui.ViewModel.HRScreenViewModel;

import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.TransportMoulde.SiteModel;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;
import Service.ServiceFactory;

public class AddBranchSiteScreenViewModel {
    private BackendControllerTransport controllerTransport;
    private BackendController controller;
    public AddBranchSiteScreenViewModel(){
        this.controller=BackendController.getInstance();
        this.controllerTransport=BackendControllerTransport.getInstance();
    }
    public SiteModel addSite(String address,String phoneNumber,String contactPerson){
        try {
            SiteModel siteModel=controllerTransport.addSite(address, phoneNumber, contactPerson);
            return  siteModel;
        }catch (Exception e){
            return  null;
        }
    }
    public BranchModel addBranch(String name, String Address){
        try {
            BranchModel branchModel=controller.addBranch(name,Address);
            return branchModel;
        }catch (Exception e){
            return null;
        }
    }
}
