package Ui.ViewModel;

import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.WorkerMoudle.AuthorityModel;
import PresentationLayer.WorkerMoudle.BackendController;
import Service.ServiceFactory;

public class LoginScreenViewModel {

    private String message;
    private BackendController controller;
    public LoginScreenViewModel(){
        this.message="error";
        ServiceFactory serviceFactory=ServiceFactory.getInstance();
        serviceFactory.LoadData();
        this.controller=BackendController.getInstance();
    }
    public AuthorityModel Login(String id,String password){
        try {
            AuthorityModel authorityModel=controller.login(id,password);
            return authorityModel;
        }catch (Exception e){
            message=e.getMessage();
            return  null;
        }
    }
    public String isError(){
        return  message;
    }




}
