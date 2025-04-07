package PresentationLayer;
import DomainLayer.ShiftBL;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.text.DateFormat;

public class AuthorityScreen {
    private BackendController controller=new BackendController();
    private String LoginId;
    public AuthorityScreen() {
    }
    public void LoginScreen(){
        boolean stop=false;
        Scanner scanner = new Scanner(System.in);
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
                System.out.println("HR");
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
            System.out.println("choose the number of the action you want to do");
            String actionNumber = scanner.nextLine();
            if(actionNumber.equals("1")){
                controller.logout(LoginId);
                stop=true;
            }
            else if(actionNumber.equals("2")){
                System.out.println("which date?");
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
                controller.addInlay(date, type, LoginId);
                stop = true;
            }
            else {
                System.out.println("Invalid action");
            }
        }
    }
    public void ShiftManagerScreen(){

    }
    public void HRScreen(){
        System.out.println("HR");

    }
    private ShiftBL.shiftType parseShiftType(String type){
        if(type.equals("1"))
            return ShiftBL.shiftType.Day;
        else if (type.equals("2"))
            return ShiftBL.shiftType.Night;
        else
            return null;
    }
}
