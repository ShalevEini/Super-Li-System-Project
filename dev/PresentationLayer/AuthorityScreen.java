package PresentationLayer;
import DomainLayer.ShiftBL;

import java.text.SimpleDateFormat;
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.text.DateFormat;

public class AuthorityScreen {
    private BackendController controller=new BackendController();
    private String LoginId;
    public AuthorityScreen() {
    }
    public void LoginScreen()  {
        boolean stop=false;
        System.out.println(new File("test.txt").getAbsolutePath());
        File file = new File("test.txt");
        controller.CreateData();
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
        while(!stop){
            System.out.println("Enter id");
            String id = scanner.nextLine();
            System.out.println("password");
            String password = scanner.nextLine();
            try{
                AuthorityModel Authority=controller.login(id, password);
                LoginId=id;
                whichAuthority(Authority);
            }catch (Exception e){
                System.out.println(e.getMessage());
            }

        }
    }
    public void whichAuthority(AuthorityModel Authority){
        switch(Authority){
            case HR -> {
                HRScreen();
            }
            case ShiftManager -> {
                ShiftManagerScreen();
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
            System.out.println("1.logout");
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
                System.out.println("which date?");
                Date date;
                try{
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    date = sdf.parse(scanner.nextLine());
                } catch (Exception e){
                    System.out.println("illegal date");
                    break;
                }
                System.out.println("whichShift?\n1 - day shift\n2- night shift");
                ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                if(type == null){
                    System.out.println("illegal choice");
                    break;
                }
                try{
                    controller.addInlay(date, type, LoginId);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }

            } else if (actionNumber.equals("3")) {
                try {
                    System.out.println("which date?");
                    Date date;
                    try{
                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                        date = sdf.parse(scanner.nextLine());
                    } catch (Exception e){
                        System.out.println("illegal date");
                        break;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                    if(type == null){
                        System.out.println("illegal choice");
                        break;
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
            System.out.println("1.logout");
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
                        System.out.println(w.toString());
                    }
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if(actionNumber.equals("3")){
                System.out.println("please specify the date of shift in which you are shift manager");
                Date date;
                try{
                    date = DateFormat.getInstance().parse(scanner.next());
                } catch (Exception e){
                    System.out.println("illegal date");
                    break;
                }
                System.out.println("whichShift?\n1 - day shift\n2- night shift");
                ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                if(type == null){
                    System.out.println("illegal choice");
                    break;
                }
                try{
                    controller.addInlay(date, type, LoginId);
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("4")) {
                try {
                    System.out.println("which date?");
                    Date date;
                    try {
                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                        date = sdf.parse(scanner.nextLine());
                    } catch (Exception e) {
                        System.out.println("illegal date");
                        break;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                    if (type == null) {
                        System.out.println("illegal choice");
                        break;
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
            System.out.println("which action do you want to do");
            System.out.println("1.logout");
            System.out.println("2.See Workers Details");
            System.out.println("3.Add Worker");
            System.out.println("4.Remove Worker");
            System.out.println("5.Add Worker Role");
            System.out.println("6.Add Role");
            System.out.println("7.Add Branch");
            System.out.println("8.Switch Workers");
            System.out.println("9.Assign Workers");
            System.out.println("10.Remove worker from shift");
            System.out.println("11.Delete shift");
            System.out.println("12.Add shift");
            System.out.println("13.Add Worker to shift");
            System.out.println("14.View shift");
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
                try{
                    System.out.println("give Id of worker number 1");
                    String id1 = scanner.nextLine();
                    System.out.println("give the date of the shift worker 1 was assigned to");
                    Date date1;
                    try{
                        date1 = DateFormat.getInstance().parse(scanner.next());
                    } catch (Exception e){
                        System.out.println("illegal date");
                        break;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type1 = parseShiftType(scanner.nextLine());
                    if(type1 == null){
                        System.out.println("illegal choice");
                        break;
                    }
                    System.out.println("give Id of worker number 2");
                    String id2 = scanner.nextLine();
                    System.out.println("give the date of the shift worker 1 was assigned to");
                    Date date2;
                    try{
                        date2 = DateFormat.getInstance().parse(scanner.next());
                    } catch (Exception e){
                        System.out.println("illegal date");
                        break;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type2 = parseShiftType(scanner.nextLine());
                    if(type2 == null){
                        System.out.println("illegal choice");
                        break;
                    }
                    BranchModel branch1 = controller.getWorkerBranch(id1);
                    BranchModel branch2 = controller.getWorkerBranch(id2);
                    List<WorkerModel> workers = controller.SwitchWorker(date1, type1, branch1.getBranchName(), date2, type2, branch2.getBranchName(), id1, id2);
                    System.out.println(workers);
                } catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("9")) {
                try{
                    System.out.println("what is the shift's branch");
                    String branch = scanner.nextLine();
                    System.out.println("what is the date");
                    Date date;
                    try{
                        date = DateFormat.getInstance().parse(scanner.next());
                    } catch (Exception e){
                        System.out.println("illegal date");
                        break;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                    if(type == null){
                        System.out.println("illegal choice");
                        break;
                    }
                    ShiftModel shift=controller.ViewShiftHR(date,type,branch);
                    System.out.println(shift.howMuchWorkerYouNeed());
                    boolean legalShift = false;
                    boolean finish = false;
                    while (!finish){
                        System.out.println("enter worker id to view assignments");
                        String id = scanner.nextLine();
                        if(!controller.didWorkerAddInlay(id, date, branch , type))
                            System.out.println("alert: "+id+" did not submit inlay to shift");
                        System.out.println("choose role in the shift for:" + id);
                        System.out.println(controller.getAllTheWorkersRoles(id));
                        String role = scanner.next();
                        controller.tryToAssignWorkerToShift(id, role, date, type, branch);
                        legalShift = controller.isShiftMeetingCriteria(date, type, branch);
                        if(legalShift)
                            System.out.println("criteria for the shift were met");
                        System.out.println("to finish choosing, press -1");
                        if(scanner.nextLine().equals("-1"))
                            finish = true;
                    }
                    if(!legalShift){
                        System.out.println("criteria were not met, you should try again!");
                        controller.deleteWorkersOfShift(date, type, branch);
                    }
                } catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("10")) {
                try{
                    System.out.println("what is the shift's branch");
                    String branch = scanner.nextLine();
                    System.out.println("what is the date");
                    Date date;
                    try{
                        date = DateFormat.getInstance().parse(scanner.next());
                    } catch (Exception e){
                        System.out.println("illegal date");
                        break;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                    if(type == null){
                        System.out.println("illegal choice");
                        break;
                    }
                    System.out.println("id of worker to remove from shift");
                    String id = scanner.nextLine();
                    controller.removeWorkerFromShift(date, type, branch, id);
                } catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if(actionNumber.equals("11")){
                try {
                    System.out.println("what is the shift's branch");
                    String branch = scanner.nextLine();
                    System.out.println("what is the date");
                    Date date;
                    try {
                        date = DateFormat.getInstance().parse(scanner.next());
                    } catch (Exception e) {
                        System.out.println("illegal date");
                        break;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                    if (type == null) {
                        System.out.println("illegal choice");
                        break;
                    }
                    controller.deleteShift(date, type, branch);
                }  catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if(actionNumber.equals("12")){
                try {
                    System.out.println("what is the shift's branch");
                    String branch = scanner.nextLine();
                    System.out.println("what is the date");
                    Date date;
                    try {
                        date = DateFormat.getInstance().parse(scanner.next());
                    } catch (Exception e) {
                        System.out.println("illegal date");
                        break;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                    if (type == null) {
                        System.out.println("illegal choice");
                        break;
                    }
                    Dictionary<String, Integer> howMuchYouNeed = new Hashtable<>();
                    boolean finish = false;
                    while(!finish){
                        System.out.println("enter new role to have limit");
                        String role = scanner.nextLine();
                        System.out.println("enter minimum amount");
                        Integer sum = scanner.nextInt();
                        howMuchYouNeed.put(role, sum);
                        System.out.println("type -1 to end");
                        finish = scanner.nextLine().equals("-1");
                    }
                    controller.addShift(date, type, branch, howMuchYouNeed);
                } catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } else if (actionNumber.equals("13")) {
                try{
                    System.out.println("what is the shift's branch");
                    String branch = scanner.nextLine();
                    System.out.println("what is the date");
                    Date date;
                    try{
                        date = DateFormat.getInstance().parse(scanner.next());
                    } catch (Exception e){
                        System.out.println("illegal date");
                        break;
                    }
                    System.out.println("whichShift?\n1 - day shift\n2- night shift");
                    ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                    if(type == null){
                        System.out.println("illegal choice");
                        break;
                    }
                    System.out.println("enter worker id to view assignments");
                    String id = scanner.nextLine();
                    if(!controller.didWorkerAddInlay(id, date, branch , type))
                        System.out.println("alert: "+id+" did not submit inlay to shift");
                    System.out.println("choose role in the shift for:" + id);
                    System.out.println(controller.getAllTheWorkersRoles(id));
                    String role = scanner.next();
                    controller.tryToAssignWorkerToShift(id, role, date, type, branch);
                } catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            else if (actionNumber.equals("14")) {
                System.out.println("which date?");
                Date date;
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    date = sdf.parse(scanner.nextLine());
                } catch (Exception e) {
                    System.out.println("illegal date");
                    break;
                }
                System.out.println("whichShift?\n1 - day shift\n2- night shift");
                ShiftBL.shiftType type = parseShiftType(scanner.nextLine());
                if (type == null) {
                    System.out.println("illegal choice");
                    break;
                }
                System.out.println("enter branch");
                String branch = scanner.nextLine();
                System.out.println(controller.ViewShiftHR(date, type, branch));
            }
            else {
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
        for(String role:roles){
            if(!role.equals("HR")){
                System.out.println("those the worker do this role: "+role);
                System.out.println("answer Yes or No");
                String answer = scanner.nextLine();
                if(answer.equals("Yes")){
                    WorkerRoles.add(role);
                }
            }

        }
        return controller.addWorker(id,name,branch,bank_Name,bank_Branch,bank_Number,salary,terms_of_employment,WorkerRoles,password);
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
            System.out.println(role+" , ");
        }
        System.out.println("write which role you want to add");
        String role = scanner.nextLine();
        WorkerModel w=controller.addWorkerRole(role,id);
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
        return controller.addBranch(name,Address);
    }
}
