package PresentationLayer;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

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
}
