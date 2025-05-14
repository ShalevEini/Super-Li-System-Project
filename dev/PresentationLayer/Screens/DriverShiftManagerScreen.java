package PresentationLayer.Screens;

import DomainLayer.ShiftBL;
import General.LicenseType;
import PresentationLayer.BackendController;
import PresentationLayer.FacadeModel;
import PresentationLayer.ShiftModel;
import PresentationLayer.ShipmentsPL.BackendControllerTransport;
import PresentationLayer.ShipmentsPL.ItemModel;
import PresentationLayer.ShipmentsPL.TransportDocumentModel;
import PresentationLayer.ShipmentsPL.TransportModel;
import PresentationLayer.WorkerModel;
import PresentationLayer.WorkersModels.DriverModel;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class DriverShiftManagerScreen implements Screen {
    // This class is responsible for displaying the driver screen and handling user input.
    private BackendControllerTransport backendControllerTransport;
    private BackendController backendController;
    private String login;
    public DriverShiftManagerScreen(BackendControllerTransport backendControllerTransport,BackendController backendController,String login) {
        this.backendControllerTransport = backendControllerTransport;
        this.backendController=backendController;
        this.login=login;
    }
    public void show() {
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("---DRIVER MENU---");
            System.out.println("1. View Future Shipments");
            System.out.println("2. View completed Shipments");
            System.out.println("3. Add inlay");
            System.out.println("4. view my shift");
            System.out.println("5. see workers Details");

            System.out.println("5. Exit");
            String menuLine = "Choose an option: ";
            String answer=scanner.nextLine();
            boolean isEnd=processSelection(answer);
            if(isEnd){
                break;
            }
        }
    }
    private boolean processSelection(String selection) {
        switch (selection) {
            case "1" -> {
                getTransportMapFuture();
                return  false;
            }
            case "2" -> {
                getTransportMapComplited();
                return  false;
            }
            case "3" -> {
                Addinlay();
                return  false;
            }
            case "4" -> {
                ViewMyShift();
                return  false;
            }
            case "5" -> {
                SeeWorkerDetails();
                return  false;
            }
            case "6"->{
                logout();
                return  true;
            }

            default -> System.out.println("Unexpected value: " + selection);
        };
        return false;
    }
    public void getTransportMapFuture(){
        try {
            System.out.println("wfewsgfew");

            List<TransportModel> transportModelList=backendControllerTransport.getTransportForWorkers(login);
            System.out.println("the transports");
            for (TransportModel transportModel:transportModelList){
                if(transportModel.getDateTime().isAfter(LocalDateTime.now())){
                    System.out.println(transportModel.toString());
                }
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void getTransportMapComplited(){
        try {

            List<TransportModel> transportModelList=backendControllerTransport.getTransportForWorkers(login);
            System.out.println("the transports");
            for (TransportModel transportModel:transportModelList){
                if(transportModel.getDateTime().isBefore(LocalDateTime.now())){
                    System.out.println(transportModel.toString());
                }
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public  void Addinlay(){
        Date date=getDateDay();
        if(date==null){
            return;
        }

        ShiftBL.shiftType type=getShiftBL();
        if(type==null){
            return;
        }
        try{
            backendController.addInlay(date, type, login);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void ViewMyShift(){
        try {
            Date date=getDateDay();
            if(date==null){
                return;
            }
            ShiftBL.shiftType type=getShiftBL();
            if(type==null){
                return;
            }
            ShiftModel shiftModel = backendController.ViewShift(login, date, type);
            System.out.println(shiftModel.toString());
        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
    }
    public  void SeeWorkerDetails(){
        try {
            List<WorkerModel> workerModels=backendController.seeWorkersDetails();
            for(WorkerModel w:workerModels){
                if(!w.getName().equals("1")){
                    System.out.println(w.toString());

                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public  void logout(){
        try{
            WorkerModel w= backendController.logout(login);
            System.out.println(w.getName()+" logout successful");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public Date getDateDay(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("what is the date");
        System.out.println("format dd/MM/yyyy");
        Date date;
        try{
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String input = scanner.nextLine(); // read full line including spaces
            date = sdf.parse(input);
        } catch (Exception e){
            System.out.println("illegal date");
            return  null;
        }
        return date;
    }
    public ShiftBL.shiftType getShiftBL(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("whichShift?\n1 - day shift\n2- night shift");
        ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
        if(type == null){
            System.out.println("illegal choice");
        }
        return type;
    }
    private LicenseType parseLicenseType(String type) {
        switch (type.toUpperCase()) {
            case "A":
                return LicenseType.A;
            case "B":
                return LicenseType.B;
            case "C":
                return LicenseType.C; // תיקון כאן
            case "D":
                return LicenseType.D;
            default:
                return null;
        }
    }
    private ShiftBL.shiftType parseShiftType(String type) {
        if (type.equals("1"))
            return ShiftBL.shiftType.Day;
        else if (type.equals("2"))
            return ShiftBL.shiftType.Night;
        else
            return null;
    }

}
