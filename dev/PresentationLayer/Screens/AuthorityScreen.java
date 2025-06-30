package PresentationLayer.Screens;
import DomainLayer.Shift.ShiftBL;
import General.GlobalContext;
import General.LicenseType;
import PresentationLayer.Inventory.InventoryMenu;
import PresentationLayer.Suppliers.SupplierMenu;
import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.TransportMoulde.TransportModel;
import PresentationLayer.WorkerMoudle.*;
import Service.ServiceFactory;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

public class AuthorityScreen {
    private BackendController controller;
    private  BackendControllerTransport controllerTransport;
    private String LoginId;
    private boolean isLoad=false;
    public AuthorityScreen() {
        ServiceFactory serviceFactory=ServiceFactory.getInstance();
        this.controller=BackendController.getInstance();
        this.controllerTransport=BackendControllerTransport.getInstance();
    }
    public void LoadData(){
        if(!isLoad){
            controller.LoadData();
            isLoad=true;
        }
    }
    public void LoginScreen() {
        boolean stop=false;

//        System.out.println("Path: " + file.getAbsolutePath());
//        System.out.println("Exists: " + file.exists());
        Scanner scanner=new Scanner(System.in);
//        try {
//            scanner = new Scanner(file);
//            controller.CreateData();
//
//        }catch (Exception e){
//
//        }
        while(!stop)
        {
//            if(!isLoad){
//                System.out.println("do you want to load data answer yes or no");
//                String answer=scanner.nextLine();
//                if(answer.equals("yes"))
//                {
//                    LoadData();
//                }
//            }

            System.out.println("Enter id");
            String id = scanner.nextLine();
            System.out.println("password");
            String password = scanner.nextLine();
            try{
                if(id.equals("-1")){
                    ManagerScreen screen=new ManagerScreen();
                    AuthorityModel Authority=controller.login("1", "1");
                    screen.show();
                } else if (id.equals("-2")) {
                    new InventoryMenu().start();
                } else if (id.equals("-3")) {
                    new SupplierMenu().start();
                } else {
                    AuthorityModel Authority=controller.login(id, password);
                    LoginId=id;
                    whichAuthority(Authority);
                }

            }catch (Exception e){
                System.out.println(e.getMessage());
            }

        }
    }
    public void whichAuthority(AuthorityModel Authority){

        switch(Authority){
            case HR -> {
//                if(!GlobalContext.isLogin){
                    ServiceFactory.getInstance().LoadData();

                HRScreen();
            }
            case ShiftManager -> {
                ShiftManagerScreen();
            }
            case ShipmentManager ->
            {
                new ShipmentManagerScreen(controllerTransport,controller,LoginId).show();
                break;
            }
            case Driver ->{
                new DriverScreen(controllerTransport,controller,LoginId).show();
            }
            case DriverAndShiftManager ->{
                new DriverShiftManagerScreen(controllerTransport,controller,LoginId).show();
            }
            default -> {
                WorkerScreen();
            }
        }
    }
    public void WorkerScreen(){
        boolean stop=false;
        Scanner scanner = new Scanner(System.in);
        while(!stop){
            System.out.println("which action do you want to do");
            if(GlobalContext.isLogin){
                System.out.println("1. logout");
            }
            System.out.println("2.add inlay");
            System.out.println("3.view my shift");
            System.out.println("choose the number of the action you want to do");
            String actionNumber = scanner.nextLine();
            if(actionNumber.equals("1")){
                try{
                    WorkerModel w= controller.logout(LoginId);
                    System.out.println(w.getName()+" logout successful");
                    stop=true;
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if(actionNumber.equals("2")){
                Date date=getDateDay();
                if(date==null){
                    continue;
                }

                ShiftBL.shiftType type=getShiftBL();
                if(type==null){
                    continue;
                }
                try{
                    controller.addInlay(date, type, LoginId);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }

            } else if (actionNumber.equals("3")) {
                try {
                    Date date=getDateDay();
                    if(date==null){
                        continue;
                    }
                    ShiftBL.shiftType type=getShiftBL();
                    if(type==null){
                        continue;

                    }
                    ShiftModel shiftModel= controller.ViewShift(LoginId, date, type);
                    System.out.println(shiftModel.toString());
                }catch (Exception e){
                    System.out.println(e.getMessage());

                }
            } else {
                System.out.println("Invalid action");
            }
        }
    }
    public void ShiftManagerScreen(){
        boolean stop=false;
        Scanner scanner = new Scanner(System.in);
        while(!stop){
            System.out.println("which action do you want to do");
            if(GlobalContext.isLogin){
                System.out.println("1. logout");
            }
            System.out.println("2.See Workers Details");
            System.out.println("3.add inlay");
            System.out.println("4.view my shift");

            System.out.println("choose the number of the action you want to do");
            String actionNumber = scanner.nextLine();
            if(actionNumber.equals("1")){
                try{
                    WorkerModel w= controller.logout(LoginId);
                    System.out.println(w.getName()+" logout successful");
                    stop=true;
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if(actionNumber.equals("2")){
                try {
                    List<WorkerModel> workerModels=controller.seeWorkersDetails();
                    for(WorkerModel w:workerModels){
                        if(!w.getName().equals("1")){
                            System.out.println(w.toString());

                        }
                    }
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if(actionNumber.equals("3")){
                System.out.println("please specify the date of shift in which you are shift manager");
                Date date=getDateDay();
                if(date==null){
                    continue;
                }
                ShiftBL.shiftType type=getShiftBL();
                if(type==null){
                    continue;

                }

                try{
                    controller.addInlay(date, type, LoginId);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("4")) {
                try {
                    Date date=getDateDay();
                    if(date==null){
                        continue;
                    }
                    ShiftBL.shiftType type=getShiftBL();
                    if(type==null){
                        continue;
                    }
                    ShiftModel shiftModel = controller.ViewShift(LoginId, date, type);
                    System.out.println(shiftModel.toString());
                } catch (Exception e) {
                    System.out.println(e.getMessage());

                }
            }
            else {
                System.out.println("Invalid action");
            }

        }

    }
    public void HRScreen(){
        boolean stop=false;
        Scanner scanner = new Scanner(System.in);
        while(!stop){
            System.out.println("\nAvailable Actions:");
            System.out.println("==============================");
            if(GlobalContext.isLogin){
                System.out.println("1. logout");
            }
            System.out.println(" 2. See Worker Details");
            System.out.println(" 3. Add Worker");
            System.out.println(" 4. Remove Worker");
            System.out.println(" 5. Add Role to Worker");
            System.out.println(" 6. Add New Role");
            System.out.println(" 7. Add New Branch");
            System.out.println(" 8. Switch Workers (After shift assigned)");
            System.out.println(" 9. Assign Workers to Shift (Before assigned)");
            System.out.println("10. Remove Worker from Shift (After assigned)");
            System.out.println("11. Delete Shift");
            System.out.println("12. Add New Shift");
            System.out.println("13. Add Worker to Shift (After assigned)");
            System.out.println("14. View Specific Shift");
            System.out.println("15. Show All Shifts");
            System.out.println("16. Show All Branches");
            System.out.println("17. Show All Roles");
            System.out.println("18. Add inlay for worker");
            System.out.println("==============================");
            System.out.print("Choose the number of the action you want to perform: ");
            String actionNumber = scanner.nextLine();
            if(actionNumber.equals("1")&& GlobalContext.isLogin){
                try{
                    WorkerModel w= controller.logout(LoginId);
                    System.out.println(w.getName()+" logout successful");
                    stop=true;
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if(actionNumber.equals("2")){
                try {
                    List<WorkerModel> workerModels=controller.seeWorkersDetails();
                    for(WorkerModel w:workerModels){
                        System.out.println(w.toString());
                    }
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("3")) {
                try {
                    WorkerModel workerModels= AddWorkerScreen();
                    System.out.println(workerModels.getName()+" Added successful");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("4")) {
                try {
                    System.out.println("give the id of the worker you want to fire");
                    String id = scanner.nextLine();
                    WorkerModel workerModels= controller.removeWorker(id);
                    System.out.println(workerModels.getName()+" fired successful");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("5")) {
                try {
                    WorkerModel w= AddWorkerRole();
                    System.out.println(w.getName()+" Added Role successful");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("6")) {
                try {
                    RoleModel w= AddRole();
                    System.out.println(w.getRoleName()+" Added Role successful");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("7")) {
                try {
                    BranchModel w= AddBranch();
                    System.out.println(w.getBranchName()+" Added Branch successful");
                }catch (Exception e){

                    System.out.println(e.getMessage());
                }
            } else if(actionNumber.equals("8")){
                boolean isHere=true;
                try{
                    System.out.println("give Id of worker number 1");
                    String id1 = scanner.nextLine();
                    System.out.println("give the date of the shift worker 1 was assigned to");
                    System.out.println("format dd/MM/yyyy");
                    Date date1;
                    try{
                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                        String input = scanner.nextLine(); // read full line including spaces
                        date1 = sdf.parse(input);
                    } catch (Exception e){
                        System.out.println("illegal date");
                        continue;
                    }
                    Date currDate = new Date();
                    if(currDate.after(date1)){
                        System.out.println("provided date for shift has already passed");
                        continue;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type1 = parseShiftType(scanner.nextLine());
                    if(type1 == null){
                        System.out.println("illegal choice");
                        continue;
                    }
                    System.out.println("give Id of worker number 2");
                    String id2 = scanner.nextLine();
                    System.out.println("give the date of the shift worker 2 was assigned to");
                    System.out.println("format dd/MM/yyyy");

                    Date date2;
                    try{
                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                        String input = scanner.nextLine(); // read full line including spaces
                        date2 = sdf.parse(input);

                    } catch (Exception e){
                        System.out.println("illegal date");
                        continue;
                    }
                    Date currDate1 = new Date();
                    if(currDate1.after(date2)){
                        System.out.println("provided date for shift has already passed");
                        continue;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type2 = parseShiftType(scanner.nextLine());
                    if(type2 == null){
                        System.out.println("illegal choice");
                        continue;
                    }
                    BranchModel branch1 = controller.getWorkerBranch(id1);
                    BranchModel branch2 = controller.getWorkerBranch(id2);

                    List<WorkerModel> workers = controller.SwitchWorker(date1, type1, branch1.getBranchName(), date2, type2, branch2.getBranchName(), id1, id2);
                    try {
                        SwitchDrivers(id1,id2,convertToLocalDateTime(date1),convertToLocalDateTime(date2),type1,type2);
                        System.out.println(workers);

                    }catch (Exception e){
                        controller.SwitchWorker(date1, type1, branch2.getBranchName(), date2, type2, branch1.getBranchName(), id1, id2);
                        System.out.println(e.getMessage());
                    }
                } catch (Exception e){

                    System.out.println(e.getMessage());

                }
            } else if (actionNumber.equals("9")) {
                System.out.println("what is the shift's branch");
                String branch = scanner.nextLine();
                Date date=getDateDay();
                if(date==null){
                    continue;
                }
                Date currDate = new Date();
                if(currDate.after(date)){
                    System.out.println("provided date for shift has already passed");
                    continue;
                }

                ShiftBL.shiftType type=getShiftBL();
                if(type==null){
                    continue;
                }

                boolean isSubmit= controller.isSubmit(date,type,branch);
                if(isSubmit){
                    System.out.println("you already do assign to this shift");
                    continue;
                }
                try{

                    ShiftModel shift=controller.ViewShiftHR(date,type,branch);
                    List<WorkerModel> canWork=controller.getAllthePosibleWorker(branch,date,type);
                    List<WorkerModel> notWork =controller.getAllTheWorkerOfTheBranchWhoDidnotSubmitInlay(branch,date,type);
                    System.out.println("this is the workers that submit inlay to this shift");
                    printWorkers(canWork);
                    System.out.println("this is the workers that not submit inlay to this shift");
                    printWorkers(notWork);
                    System.out.println(shift.howMuchWorkerYouNeed());
                    boolean legalShift = false;
                    boolean finish = false;
                    while (!finish){
                        System.out.println("enter worker id to view assignments");
                        String id = scanner.nextLine();
                        if(!controller.didWorkerAddInlay(id, date, branch , type)) {
                            System.out.println("alert: " + id + " did not submit inlay to shift");
                            System.out.println("do you want to put him in the shift answer yes or no ");
                            String answer = scanner.nextLine();
                            if(!answer.equals("yes")){
                                System.out.println("to finish choosing, write stop to continue press any other button");
                                if(scanner.nextLine().equals("stop")){
                                    finish = true;
                                }
                                continue;

                            }
                        }
                        System.out.println("choose role in the shift for:" + id);
                        System.out.println(controller.getAllTheWorkersRoles(id));
                        String role = scanner.nextLine();
                        controller.tryToAssignWorkerToShift(id, role, date, type, branch);
                        legalShift = controller.isShiftMeetingCriteria(date, type, branch);
                        if(legalShift)
                            System.out.println("criteria for the shift were met");
                        System.out.println("to finish choosing, write stop to continue press any other button");
                        if(scanner.nextLine().equals("stop")){
//                            System.out.println("finish choosing, press -2");
                            finish = true;

                        }
                    }
                    if(!legalShift){
                        System.out.println("criteria were not met, you should try again!");
                        controller.deleteWorkersOfShift(date, type, branch);
                    }else {
//                        controller.submit(date, type, branch);
                    }
                } catch (Exception e){
                    try{
                        System.out.println(e.getMessage());
                        controller.deleteWorkersOfShift(date, type, branch);//error in adding to shify should revert the shift to beginning empty
                    } catch (Exception e1){
                        System.out.println(e1.getMessage());
                    }
                }
            } else if (actionNumber.equals("10")) {
                try{
                    System.out.println("what is the shift's branch");
                    String branch = scanner.nextLine();
                    Date date=getDateDay();
                    if(date==null){
                        continue;
                    }
                    Date currDate = new Date();
                    if(currDate.after(date)){
                        System.out.println("provided date for shift has already passed");
                        continue;
                    }
//                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type=getShiftBL();
                    if(type==null){
                        continue;
                    }
                    System.out.println("id of worker to remove from shift");
                    String id = scanner.nextLine();
                    boolean canRemove= controllerTransport.canRemove(id,date,type);
                    if(canRemove){
                        controller.removeWorkerFromShift(date, type, branch, id);

                    }
                    else {
                        System.out.println("you can not remove worker because he have transport");
                    }
                } catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if(actionNumber.equals("11")){
                try {
                    System.out.println("what is the shift's branch");
                    String branch = scanner.nextLine();
                    Date date=getDateDay();
                    if(date==null){
                        continue;
                    }
                    Date currDate = new Date();
                    if(currDate.after(date)){
                        System.out.println("provided date for shift has already passed");
                        continue;
                    }
                    ShiftBL.shiftType type=getShiftBL();
                    if(type==null){
                        continue;
                    }
                    controller.deleteShift(date, type, branch);
                }  catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if(actionNumber.equals("12")){
                try {
                    System.out.println("what is the shift's branch");
                    String branch = scanner.nextLine();
                    Date date=getDate();
                    if(date==null){
                        continue;
                    }
                    Date currDate = new Date();
                    if(currDate.after(date)){
                        System.out.println("provided date for shift has already passed");
                        continue;
                    }
                    ShiftBL.shiftType type=getShiftBL();
                    if(type==null){
                        continue;
                    }
                    Dictionary<String, Integer> howMuchYouNeed = new Hashtable<>();
                    boolean finish = false;
                    boolean shiftManagerMentioned = false;
                    while(!finish){
                        System.out.println("enter new role to have limit");
                        String role = scanner.nextLine();
                        boolean isExist=isExistrole(role);
                        if(!isExist){
                            System.out.println("you do not have this role");
                            continue;
                        }

                        System.out.println("enter minimum amount");
                        Integer sum = scanner.nextInt();
                        scanner.nextLine();

                        if(controller.howMuchFromThisRole(role) < sum){
                            System.out.println("you don't have enough workers of this role!");
                            System.out.println("do you still want to put worker in this role answer yes or no");
                            String answer = scanner.nextLine();
                            if(answer.equals("yes")){
                                howMuchYouNeed.put(role, sum);

                            }
                            if(answer.equals("no")){
                                finish = true;
                            }
                            System.out.println("type -1 to end or 1 to continue");
                            finish = scanner.nextLine().equals("-1");

                            continue;
                        }
                        howMuchYouNeed.put(role, sum);
                        if(!shiftManagerMentioned){
                            shiftManagerMentioned = role.equals("Shift manager");
                        }
                        System.out.println("type -1 to end or 1 to continue");
                        finish = scanner.nextLine().equals("-1");


                    }
                    if(!shiftManagerMentioned){
                        howMuchYouNeed.put("Shift manager",1);//must have at least 1 shift manager
                    }
                    System.out.println("How Much Time The Shift ");
                    double time = scanner.nextDouble();
                    scanner.nextLine();
                    controller.addShift(date, type, branch, howMuchYouNeed,time);
                } catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("13")) {
                try{
                    System.out.println("what is the shift's branch");
                    String branch = scanner.nextLine();
                    Date date=getDateDay();
                    if(date==null){
                        continue;
                    }
                    Date currDate = new Date();
                    if(currDate.after(date)){
                        System.out.println("provided date for shift has already passed");
                        continue;
                    }
                    ShiftBL.shiftType type=getShiftBL();
                    if(type==null){
                        continue;
                    }
                    boolean isSubmit= controller.isSubmit(date, type, branch);
                    if(!isSubmit){
                        System.out.println("first submit the shift then add workers");
                        continue;
                    }
                    ShiftModel shift=controller.ViewShiftHR(date,type,branch);
                    List<WorkerModel> canWork=controller.getAllthePosibleWorker(branch,date,type);
                    List<WorkerModel> notWork =controller.getAllTheWorkerOfTheBranchWhoDidnotSubmitInlay(branch,date,type);
                    System.out.println("this is the workers that submit inlay to this shift");
                    printWorkers(canWork);
                    System.out.println("this is the workers that not submit inlay to this shift");
                    printWorkers(notWork);
                    System.out.println("enter worker id to view assignments");
                    String id = scanner.nextLine();
                    if(!controller.didWorkerAddInlay(id, date, branch , type)) {
                        System.out.println("alert: " + id + " did not submit inlay to shift");
                        System.out.println("do you want to put him in the shift answer yes or no ");
                        String answer = scanner.nextLine();
                        if(!answer.equals("yes")){
                            continue;
                        }
                    }
                    System.out.println("choose role in the shift for:" + id);
                    System.out.println(controller.getAllTheWorkersRoles(id));
                    String role = scanner.nextLine();
                    controller.tryToAssignWorkerToShift(id, role, date, type, branch);
                } catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if (actionNumber.equals("14")) {
                Date date=getDateDay();
                if(date==null){
                    continue;
                }
                ShiftBL.shiftType type=getShiftBL();
                if(type==null){
                    continue;
                }
                System.out.println("enter branch");
                String branch = scanner.nextLine();
                try {
                    System.out.println(controller.ViewShiftHR(date, type, branch).toString());

                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("15")) {
                try {
                    printAllTheShift();

                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("16")) {
                try {
                    printAllTheBranches();

                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if(actionNumber.equals("17")){
                try {
                    printAllTheRoles();

                }catch (Exception e){
                    System.out.println(e.getMessage());
                }

            } else if (actionNumber.equals("18")) {
                System.out.println("enter the worker who want to add inlay id");
                String id=scanner.nextLine();
                Date date=getDateDay();
                if(date==null){
                    continue;
                }
                ShiftBL.shiftType type=getShiftBL();
                if(type==null){
                    continue;
                }
                try {
                    WorkerModel workerModel=controller.addInlay(date,type,id);
                    System.out.println("the action of add inlay succeed");

                }catch (Exception e){
                    System.out.println("the action of add inlay fail");
                }


            } else {
                System.out.println("Invalid action");
            }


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
    public WorkerModel AddWorkerScreen(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter id");
        String id = scanner.nextLine();
        System.out.println("Enter name");
        String name = scanner.nextLine();
        System.out.println("Enter branch");
        String branch = scanner.nextLine();
/// bank
        System.out.println("Enter bank_Name");
        String bank_Name = scanner.nextLine();
        System.out.println("Enter bank_Branch");
        String bank_Branch = scanner.nextLine();
        System.out.println("Enter bank_Number");
        String bank_Number = scanner.nextLine();
//// work
        System.out.println("Enter salary ");
        double salary = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Enter terms_of_employment");
        String terms_of_employment = scanner.nextLine();
/// password
        System.out.println("Enter password");
        String password = scanner.nextLine();
        List<String> roles=controller.getAllTheRoles();
        List<String> WorkerRoles=new ArrayList<>();
        System.out.println("these are the roles:");
        for(String role:roles){
            if(!role.equals("HR")){
                System.out.println(role);
            }

        }
        boolean Transport=false;
        List<LicenseType> licenseTypes=new ArrayList<>();
        boolean stop =false;
        while(!stop){
            System.out.println("enter role if you want to stop write stop");

            String role = scanner.nextLine();
            if(role.equals("Transport worker")){
                licenseTypes=getLicense();
            }
            if(role.equals("HR")){
                System.out.println("you can not be HR");
            }
            else if(role.equals("stop")){
                stop =true;
            }
            else {
                boolean isExist=false;
                for(String r:roles){
                    if(r.equals(role)){
                        WorkerRoles.add(role);
                        isExist=true;
                        break;
                    }
                }
                if(!isExist){
                    System.out.println("role not found");
                }

            }
        }
        return controller.addWorker(id,name,branch,bank_Name,bank_Branch,bank_Number,salary,terms_of_employment,WorkerRoles,password,licenseTypes);
    }
    public List<LicenseType> getLicense(){
        Scanner scanner=new Scanner(System.in);
        List<LicenseType> licenses = new ArrayList<>();

        while(true){
            System.out.println("Enter license types (A/B/C/D), one per line. Type 'done' to finish:");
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
        return licenses;
    }
    public WorkerModel AddWorkerRole(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter id");
        String id = scanner.nextLine();
        List<String> roles=controller.getAllTheRoles();
        System.out.println("the roles that the worker will not have: ");
        List<String> list=controller.getAllTheWorkersRoles(id);
        for(String role:list){
            roles.remove(role);
        }
        for(String role:roles){
            if(!role.equals("HR")){
                System.out.println(role+" , ");
            }
        }
        System.out.println("write which role you want to add");
        String role = scanner.nextLine();
        List<LicenseType> list11=new ArrayList<>();
        if(role.equals("Transport worker")){
            list11=getLicense();
        }
        if(role.equals("HR")){
            throw new RuntimeException("you can not be HR");
        }

        WorkerModel w=controller.addWorkerRole(role,id,list11);
        return  w;
    }
    public RoleModel AddRole(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Role");
        String role = scanner.nextLine();
        return controller.addRole(role);
    }
    public BranchModel AddBranch(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter name");
        String name = scanner.nextLine();
        System.out.println("Enter Address");
        String Address = scanner.nextLine();
        System.out.println("Enter the phone of the connection man");
        String phone = scanner.nextLine();
        System.out.println("Enter the name of the connection man");
        String ManName = scanner.nextLine();
        controllerTransport.addSite(Address,phone,ManName);
        try {
            return controller.addBranch(name,Address);

        }catch (Exception e){
            controllerTransport.removeSite(Address);
            throw new RuntimeException(e.getMessage());
        }
    }

    public Date getDate(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("what is the date");
        System.out.println("format dd/MM/yyyy HH:mm");
        Date date;
        try{
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            String input = scanner.nextLine(); // read full line including spaces
            date = sdf.parse(input);
        } catch (Exception e){
            System.out.println("illegal date");
            return  null;
        }
        return date;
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
    public void printWorkers(List<WorkerModel> workerModels){
        for (WorkerModel w:workerModels){
            List<RoleModel> roleModels=w.getRoles();
            boolean isHR=false;
            for (RoleModel r:roleModels){
                if(r.getRoleName().equals("HR")){
                    isHR=true;
                    break;
                }
            }
            if(isHR){
                continue;
            }

            System.out.println("worker id : "+w.getId());
            System.out.println("worker name: "+w.getName());
            System.out.print("[");
            for (RoleModel r:roleModels){
                System.out.print(r+" ");
            }
            System.out.print("]");
            System.out.println();
        }
        System.out.println();

    }
    public void printAllTheShift() {
        Map<BranchModel, List<ShiftModel>> shifts = controller.getAllShifts();

        System.out.println("\n All Scheduled Shifts by Branch");
        System.out.println("====================================\n");

        if (shifts.isEmpty()) {
            System.out.println("No shifts found.\n");
            return;
        }

        for (Map.Entry<BranchModel, List<ShiftModel>> entry : shifts.entrySet()) {
            BranchModel branch = entry.getKey();
            List<ShiftModel> shiftList = entry.getValue();

            System.out.println(branch);  // משתמש ב־toString() המעוצב של BranchModel

            if (shiftList.isEmpty()) {
                System.out.println("  No shifts scheduled for this branch.\n");
            } else {
                for (ShiftModel shift : shiftList) {
                    System.out.println(shift);  // משתמש ב־toString() המעוצב של ShiftModel
                }
            }

            System.out.println("------------------------------------\n");
        }
    }
    public void printAllTheBranches() {
        List<BranchModel> branchModels = controller.getAllBranches();

        System.out.println("\n All Branches");
        System.out.println("==========================\n");

        if (branchModels == null || branchModels.isEmpty()) {
            System.out.println("No branches available.\n");
            return;
        }

        for (BranchModel branch : branchModels) {
            System.out.println(branch);  // מניח ש־toString של BranchModel מעוצב
            System.out.println("--------------------------\n");
        }
    }
    public void printAllTheRoles() {
        List<RoleModel> allRoles = controller.getAllRoles();  // מניח שזו רשימה של RoleModel

        System.out.println("\n All Defined Roles");
        System.out.println("========================\n");

        if (allRoles == null || allRoles.isEmpty()) {
            System.out.println("No roles defined.\n");
            return;
        }

        int index = 1;
        for (RoleModel role : allRoles) {
            System.out.println(index++ + ". " + role);  // משתמש ב־toString() של RoleModel
        }

        System.out.println("\n========================");
    }


    public boolean isExistrole(String role){
        List<String> roles=controller.getAllTheRoles();
        boolean isExist=false;
        for(String r:roles){
            if(r.equals(role)){
                isExist=true;
            }
        }
        return isExist;
    }
    public void SwitchDrivers(String id1,String id2,LocalDateTime date1,LocalDateTime date2,ShiftBL.shiftType type1,ShiftBL.shiftType type2){
        boolean Worker1IsDiver=controller.isDriver(id1);
        boolean Worker2IsDriver= controller.isDriver(id2);
        if(Worker1IsDiver && Worker2IsDriver){
            TransportModel transportModel1= controllerTransport.findTransportById(id1,date1,type1);
            TransportModel transportModel2= controllerTransport.findTransportById(id2,date2,type2);

            if(transportModel1!=null){
                controllerTransport.changeDriver(id1,date1,transportModel1.getTruck(),type1,id2);
            }
            if(transportModel2!=null){
                controllerTransport.changeDriver(id2,date2,transportModel2.getTruck(),type2,id1);
            }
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

    public static LocalDateTime convertToLocalDateTime(Date date) {
        return date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }
}
