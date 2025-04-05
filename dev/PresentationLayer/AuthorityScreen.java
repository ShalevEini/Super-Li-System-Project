package PresentationLayer;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class AuthorityScreen {
    private BackendController controller=new BackendController();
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

    }
    public void ShiftManagerScreen(){

    }
    public void HRScreen(){
        System.out.println("HR");

    }
}
