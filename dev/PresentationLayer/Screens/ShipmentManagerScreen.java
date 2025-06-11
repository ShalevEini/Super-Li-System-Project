package PresentationLayer.Screens;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import DomainLayer.Shift.ShiftBL;
import General.GlobalContext;
import General.LicenseType;
import PresentationLayer.WorkerMoudle.BackendController;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.TransportMoulde.*;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.ServiceFactory;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.*;

public class ShipmentManagerScreen implements Screen {
    private BackendControllerTransport backendControllerTransport;
    private BackendController backendController;
    private String login;

    public ShipmentManagerScreen(BackendControllerTransport backendControllerTransport,BackendController backendController,String login) {
        this.backendControllerTransport = backendControllerTransport;
        this.backendController=backendController;
        this.login=login;
//        ServiceFactory.getInstance().LoadData();

    }

    public void show() {
        Scanner reader = new Scanner(System.in);
        while (true) {
            displayOptions();
            String answer = reader.nextLine();
             boolean logout =processSelection(answer);
             if(logout){
                 break;
             }
        }
    }


    private void displayOptions() {
        System.out.println("\n*** Shipment Manager Menu ***");
        System.out.println("1. Create Shipments");
        System.out.println("2. Remove Shipment");
        System.out.println("3. Add Truck");
        System.out.println("4. Remove Truck");
        if(GlobalContext.isLogin){
            System.out.println("5. logout");
        }
        System.out.println("6. Add Site");
        System.out.println("7. Remove Site");
        System.out.println("8. Add Item");
        System.out.println("9. Remove Item");
        System.out.println("10. View Shipments completed");
        System.out.println("11. find transport");
        System.out.println("12. Add Item from transport");
        System.out.println("13. Remove Item from transport");
        System.out.println("14. change Driver");
        System.out.println("15.  change Truck");
        System.out.println("16. View Shipments not completed");
        System.out.println("17. get all the trucks");
        System.out.println("18. get all the sites");
        System.out.println("19. get all the items");
        System.out.println("20. get all the driver");

        System.out.print("Your choice: ");
    }

    private boolean processSelection(String selection) {
         switch (selection) {
             case "1" -> {
                 AddShipments();
                 return  false;
             }
             case "2" -> {
                 RemoveTransport();
                 return  false;
             }
            case "3" -> {
                addTruck();
                return  false;
            }
            case "4" -> {
               removeTruck();
                return  false;
            }
            case "5"->{
                 if(GlobalContext.isLogin){
                     logout();
                     return true;
                 }
                return  false;
            }
             case "6" -> {
                 AddSite();
                 return false;
             }
             case "7" -> {
                 RemoveSite();
                 return false;
             }
             case "8" -> {
                 AddItem();
                 return  false;
             }
             case "9" -> {
                 removeItem();
                 return false;
             }
             case "10" -> {
                 getTransportMapComplited();
                 return  false;
             }
             case "11" -> {
                 findTransport();
                 return  false;
             }
             case "12" -> {
                 AddItemToTransport();
                 return  false;
             }
             case "13" -> {
                 removeItemToTransport();
                 return  false;
             }
             case "14" -> {
                 changeDriver();
                 return  false;
             }
             case "15" -> {
                 changeTruck();
                 return  false;
             }
             case "16" -> {
                 getTransportMapNotComplited();
                 return  false;
             }
             case "17" -> {
                 printTruck();
                 return  false;
             }
             case "18" -> {
                 printSite();
                 return  false;
             }
             case "19" -> {
                 printItem();
                 return  false;
             }
             case "20" -> {
                 printDriver();
                 return  false;
             }
             default -> System.out.println("Unexpected value: " + selection);
        };
        return false;
    }

    public static LocalDateTime getDate() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter date and time (format: dd/MM/yyyy HH:mm): ");
        String input = scanner.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        try {
            return LocalDateTime.parse(input, formatter);
        } catch (Exception e) {
            System.out.println("Invalid format. Please use dd/MM/yyyy HH:mm");
            return null;
        }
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
    public void printAvilableBrances(Date date,ShiftBL.shiftType type){
        List<BranchModel> branchModels=backendControllerTransport.LegalBranches(date,type);
        if(branchModels.isEmpty()){
            throw new RuntimeException("there is no legal branch");
        }
        for(BranchModel branchModel:branchModels){
            System.out.println(branchModel.toString());
        }
    }
    public void printAvilableSite(Date date,ShiftBL.shiftType type){
        List<SiteModel> SiteModels=backendControllerTransport.LegalSite(date,type);
        if(SiteModels.isEmpty()){
            throw new RuntimeException("there is no legal branch");
        }
        for(SiteModel SiteModel:SiteModels){
            System.out.println(SiteModel.toString());
        }
    }

    public void AddShipments(){
        try {


            Scanner scanner = new Scanner(System.in);
            System.out.println("enter a date");
            LocalDateTime dateTime = getDate();
            if (dateTime == null) {
                return;
            }
            System.out.println("whichShift?\n1 - day shift\n2- night shift");

            ShiftBL.shiftType type1 = parseShiftType(scanner.nextLine());
            if (type1 == null) {
                System.out.println("illegal choice");
                return;
            }
            List<String> branches = new ArrayList<>();
            Date result1 = Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());

            Map<String, Map<String, Integer>> products = new HashMap<>();
            System.out.println("the avilabale branches");
            printAvilableBrances(result1,type1);
            while (true) {
                System.out.println("enter the branch name");
                String branch = scanner.nextLine();
                Date result = Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());
                try{
                    boolean isStorekeeper= backendController.isThereIsStoreKeeper(branch,result,type1);
                    if(!isStorekeeper){
                        System.out.println("you do not have storekeeper in this branch in this shift " +
                                "so you can not put transport in this branch");
                        continue;
                    }
                }catch (Exception e){
                    System.out.println(e.getMessage());
                    continue;
                }

                Map<String, Integer> produ = new HashMap<>();
                while (true) {
                    System.out.println("enter the item name");
                    String item = scanner.nextLine();
                    try {
                        backendControllerTransport.getItem(item);
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                        continue;
                    }
                    System.out.println("enter the item number");
                    Integer number = scanner.nextInt();
                    scanner.nextLine();
                    produ.put(item, number);
                    System.out.println("do you want to stop the branch order please press stop else press anything");
                    String isStop = scanner.nextLine();
                    if (isStop.equals("stop")) {
                        break;
                    }
                }
                System.out.println("do you want to stop the add transport answer yes");
                String answer =scanner.nextLine();
                if(answer.equals("yes")){
                    return;
                }

                products.put(branch, produ);
                branches.add(branch);
                System.out.println("do you want to stop the branch order please press stop else press anything");
                String isStop1 = scanner.nextLine();
                if (isStop1.equals("stop")) {
                    break;
                }

            }
            boolean isAvi = printAvilableTruck(type1, dateTime, products);
            if (!isAvi) {
                System.out.println("there is no such trucks");
                return;
            }
            String truck = null;
            while (true) {
                System.out.println("enter the truck license");
                String license = scanner.nextLine();
                boolean canUse=false;
                try {
                     canUse = backendControllerTransport.canUseTheTruck(license, dateTime, type1, products);

                }catch (Exception e){
                    System.out.println(e.getMessage());
                    System.out.println("do you want to stop the add transport answer yes");
                    String answer =scanner.nextLine();
                    if(answer.equals("yes")){
                        return;
                    }
                    continue;

                }

                if (!canUse) {
                    System.out.println("the truck is ileagal");
                } else {
                    truck = license;
                    break;
                }
                System.out.println("do you want to stop the add transport answer yes");
                String answer =scanner.nextLine();
                if(answer.equals("yes")){
                    return;
                }
            }
            String site="";
            String b=null;
            printAvilableSite(result1,type1);
            while (true){
                System.out.println("enter the name of the source");
                site=scanner.nextLine();
                try {
                    backendControllerTransport.getSite(site);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                    System.out.println("do you want to stop the add transport answer yes");
                    String answer =scanner.nextLine();
                    if(answer.equals("yes")){
                        return;
                    }
                    continue;
                }
                b= backendController.getBranchAddress(site);
                if(b==null){
                    break;
                }else {
                    try{
                        Date result = Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());
                        boolean isStorekeeper= backendController.isThereIsStoreKeeper(b,result,type1);
                        if(!isStorekeeper){
                            System.out.println("you do not have storekeeper in this branch in this shift " +
                                    "so you can not put transport in this branch 11");
                        }else {
                            break;
                        }
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                        System.out.println("do you want to stop the add transport answer yes");
                        String answer =scanner.nextLine();
                        if(answer.equals("yes")){
                            return;
                        }
                        System.out.println(e.getMessage());
                    }
                }



            }

            if (b!=null){
                if(!branches.contains(b)){
                    branches.add(b);
                }
            }
            boolean isAviW = printAvilableWorkers(branches, dateTime, type1, truck);

            String worker = null;
            while (true) {
                System.out.println("enter the worker");
                String workerID = scanner.nextLine();
                boolean canUse = backendControllerTransport.getAvilableWorker(dateTime, type1, workerID, truck);
                boolean oneOfTheBranch=backendController.oneOfTheBranches(branches,workerID);
                if (!canUse || !oneOfTheBranch) {
                    System.out.println("the worker is ileagal");
                } else {
                    worker = workerID;
                    break;
                }
                System.out.println("do you want to stop the add transport answer yes");
                String answer =scanner.nextLine();
                if(answer.equals("yes")){
                    return;
                }
            }

            TransportModel transportModel=backendControllerTransport.addTransport(type1,dateTime,truck,worker,products,site);
            if(transportModel==null){
                throw new RuntimeException("the transport do not added1");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
    public boolean printAvilableTruck(ShiftBL.shiftType type,LocalDateTime dateTime,Map<String,Map<String,Integer>> products){
        List<TruckModel> truckModels=backendControllerTransport.getAvailableTruck(dateTime,type,products);
        System.out.println("the Truck is available is");
        for(TruckModel truckModel:truckModels){
            System.out.println(truckModel.toString());
        }
        if(truckModels.isEmpty()){
            return  false;
        }
        return true;

    }
    public boolean printAvilableWorkers(List<String> branches, LocalDateTime date, ShiftBL.shiftType type, String Truck){
        List<WorkerModel> list=new ArrayList<>();
        for(String branch:branches){
            List<WorkerModel>l =backendControllerTransport.getAvailableWorker(branch,date,type,Truck);
            list.addAll(l);
        }
        if(list.isEmpty()){
            throw new RuntimeException("there is no such worker who can work in this shift");
        }
        for(WorkerModel workerModel:list){
            System.out.println(workerModel.toString());
        }
        return  true;
    }
public  void RemoveTransport(){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("enter a date");
            LocalDateTime dateTime = getDate();
            if (dateTime == null) {
                return;
            }
            System.out.println("whichShift?\n1 - day shift\n2- night shift");

            ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
            if (type == null) {
                System.out.println("illegal choice");
                return;
            }
            System.out.println("enter the worker");
            String workerID = scanner.nextLine();
            System.out.println("enter the truck license");
            String license = scanner.nextLine();
            TransportModel transportModel=backendControllerTransport.removeTransport(workerID,dateTime,license,type);
            if(transportModel==null){
                System.out.println("the transport do not added1");
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
}

    public void addTruck() {

        try {


            Scanner scanner = new Scanner(System.in);
            System.out.println("\n[Register Truck]");
            System.out.print("Truck Plate Number: ");
            String plate = scanner.nextLine();

            System.out.print("Truck Model: ");
            String model = scanner.nextLine();

            System.out.print("Truck Max Weight: ");
            double capacity = scanner.nextDouble();
            System.out.print("Truck Weight: ");
            double weight = scanner.nextDouble();

            System.out.println("Enter license types (A/B/C/D), one per line. Type 'done' to finish:");
            List<LicenseType> licenses = new ArrayList<>();
            while (true) {
                System.out.print("License type: ");
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("done")) {
                    break;
                }

                LicenseType licenseType = parseLicenseType(input);
                if (licenseType == null) {
                    System.out.println("Invalid license type. Please enter A, B, C, or D.");
                } else {
                    if(licenses.contains(licenseType)){
                        System.out.println("you add already this licence");
                    }else {
                        licenses.add(licenseType);
                    }
                }
            }
            TruckModel truckModel= backendControllerTransport.addTruck(plate, model, capacity, licenses,weight);
            if(truckModel==null){
                System.out.println("Truck remove fail");
            } else if (!truckModel.getLicensePlate().equals(plate)) {
                System.out.println("Truck remove fail");
            } else {
                System.out.println("Truck removed.");
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void removeTruck() {
        try
        {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter truck plate to delete: ");
            String plate = scanner.nextLine();
            TruckModel truckModel= backendControllerTransport.removeTruck(plate);
            if(truckModel==null){
                System.out.println("Truck remove fail");
            } else if (!truckModel.getLicensePlate().equals(plate)) {
                System.out.println("Truck remove fail");
            } else {
                System.out.println("Truck removed.");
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
    public void AddSite(){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("the address of the site");
            String address= scanner.nextLine();
            System.out.println("the phoneNumber of the site");
            String phoneNumber= scanner.nextLine();
            System.out.println("the contactPerson of the site");
            String contactPerson= scanner.nextLine();
            SiteModel siteModel=backendControllerTransport.addSite(address,phoneNumber,contactPerson);
            if(siteModel==null ){
                System.out.println("the add site action fail");
            } else if (!siteModel.getAddress().equals(address)) {
                System.out.println("the add site action fail");
            } else {
                System.out.println("the add site action succeed");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void RemoveSite(){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("the address of the site");
            String address= scanner.nextLine();

            SiteModel siteModel=backendControllerTransport.removeSite(address);
            if(siteModel==null ){
                System.out.println("the add site action fail");
            } else if (!siteModel.getAddress().equals(address)) {
                System.out.println("the add site action fail");
            } else {
                System.out.println("the add site action succeed");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void AddItem(){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("the name of the item");
            String name= scanner.nextLine();
            System.out.println("the weight of the item");
            double weight= scanner.nextDouble();
            scanner.nextLine();

            ItemModel itemModel=backendControllerTransport.addItem(name,weight);
            if(itemModel==null ){
                System.out.println("the add itemModel action fail");
            } else if (!itemModel.getName().equals(name)) {
                System.out.println("the add itemModel action fail");
            } else {
                System.out.println("the add itemModel action succeed");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void removeItem(){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("the name of the item");
            String name= scanner.nextLine();
            ItemModel itemModel=backendControllerTransport.removeItem(name);
            if(itemModel==null ){
                System.out.println("the add itemModel action fail");
            } else if (!itemModel.getName().equals(name)) {
                System.out.println("the add itemModel action fail");
            } else {
                System.out.println("the add itemModel action succeed");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());

        }
    }
    public void getTransportMapComplited(){
        try {
            List<TransportModel> transportModelList=backendControllerTransport.getTransportMap();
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
    public void findTransport(){
        try {
            Scanner scanner=new Scanner(System.in);

            System.out.println("enter a date");
            LocalDateTime dateTime = getDate();
            if (dateTime == null) {
                return;
            }
            System.out.println("whichShift?\n1 - day shift\n2- night shift");

            ShiftBL.shiftType type1 = parseShiftType(scanner.nextLine());
            if (type1 == null) {
                System.out.println("illegal choice");
                return;
            }
            System.out.println("enter a workerId");
            String workerId= scanner.nextLine();
            System.out.println("enter a Truck");
            String TruckId= scanner.nextLine();
            TransportModel transportModel=backendControllerTransport.findTransport(workerId,dateTime,TruckId,type1);
            System.out.println(transportModel.toString());
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
    public void AddItemToTransport(){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("enter a date");
            LocalDateTime dateTime = getDate();
            if (dateTime == null) {
                return;
            }
            System.out.println("whichShift?\n1 - day shift\n2- night shift");

            ShiftBL.shiftType type1 = parseShiftType(scanner.nextLine());
            if (type1 == null) {
                System.out.println("illegal choice");
                return;
            }
            System.out.println("enter a workerId");
            String workerId = scanner.nextLine();
            System.out.println("enter a Truck");
            String TruckId = scanner.nextLine();
            System.out.println("enter a Branch");
            String branch = scanner.nextLine();
            System.out.println("enter a product");
            String product = scanner.nextLine();
            System.out.println("enter a number");
            int num = scanner.nextInt();
            scanner.nextLine();
            TransportModel transportModel = backendControllerTransport.addTransportItem(num, product, workerId, branch, dateTime,
                    TruckId, type1);
            if(transportModel==null){
                System.out.println("the transport do not added1");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void removeItemToTransport(){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("enter a date");
            LocalDateTime dateTime = getDate();
            if (dateTime == null) {
                return;
            }
            System.out.println("whichShift?\n1 - day shift\n2- night shift");

            ShiftBL.shiftType type1 = parseShiftType(scanner.nextLine());
            if (type1 == null) {
                System.out.println("illegal choice");
                return;
            }
            System.out.println("enter a workerId");
            String workerId = scanner.nextLine();
            System.out.println("enter a Truck");
            String TruckId = scanner.nextLine();
            System.out.println("enter a Branch");
            String branch = scanner.nextLine();
            System.out.println("enter a product");
            String product = scanner.nextLine();
            System.out.println("enter a number");
            int num = scanner.nextInt();
            scanner.nextLine();
            TransportModel transportModel = backendControllerTransport.removeTransportItem(num, product, workerId, branch, dateTime,
                    TruckId, type1);
            if(transportModel==null){
                System.out.println("the transport do not added1");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void changeDriver(){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("enter a date");
            LocalDateTime dateTime = getDate();
            if (dateTime == null) {
                return;
            }
            System.out.println("whichShift?\n1 - day shift\n2- night shift");

            ShiftBL.shiftType type1 = parseShiftType(scanner.nextLine());
            if (type1 == null) {
                System.out.println("illegal choice");
                return;
            }
            System.out.println("enter a workerId");
            String workerId = scanner.nextLine();
            System.out.println("enter a new workerId");
            String NewWorkerId = scanner.nextLine();
            System.out.println("enter a Truck");
            String TruckId = scanner.nextLine();

            TransportModel transportModel = backendControllerTransport.changeDriver(workerId,dateTime,TruckId,type1
                    ,NewWorkerId);
            if(transportModel==null){
                System.out.println("the transport do not added1");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void changeTruck(){
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("enter a date");
            LocalDateTime dateTime = getDate();
            if (dateTime == null) {
                return;
            }
            System.out.println("whichShift?\n1 - day shift\n2- night shift");

            ShiftBL.shiftType type1 = parseShiftType(scanner.nextLine());
            if (type1 == null) {
                System.out.println("illegal choice");
                return;
            }
            System.out.println("enter a workerId");
            String workerId = scanner.nextLine();

            System.out.println("enter a Truck");
            String TruckId = scanner.nextLine();
            System.out.println("enter a new truck");
            String NewTruck = scanner.nextLine();
            TransportModel transportModel = backendControllerTransport.changeTruck(workerId,dateTime,TruckId,type1
                    ,NewTruck);
            if(transportModel==null){
                System.out.println("the transport do not added1");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void getTransportMapNotComplited(){
        try {
            List<TransportModel> transportModelList=backendControllerTransport.getTransportMap();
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
    public void printTruck(){
        List<TruckModel> truckModels=backendControllerTransport.getAllTruck();
        System.out.println("the truck");
        for(TruckModel truckModel:truckModels){
            System.out.println(truckModel.toString());
        }
    }
    public void printSite(){
        List<SiteModel> siteModels=backendControllerTransport.getAllSites();
        System.out.println("the sites");
        for(SiteModel siteModel:siteModels){
            System.out.println(siteModel.toString());
        }
    }
    public void printItem(){
        List<ItemModel> itemModels=backendControllerTransport.getAllItems();
        System.out.println("the items");
        for(ItemModel itemModel:itemModels){
            System.out.println(itemModel.toString());
        }
    }
    public void printDriver(){
        List<WorkerModel> workerModels=backendController.getAllDriver();
        System.out.println("the drivers");
        for(WorkerModel workerModel:workerModels){
            System.out.println(workerModel.toString());
        }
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