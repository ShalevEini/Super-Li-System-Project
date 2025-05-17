
import DataAccessLayer.BranchController;
import PresentationLayer.AuthorityScreen;

import java.io.FileNotFoundException;
import java.util.Date;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello, World!");
        AuthorityScreen a =new AuthorityScreen();
//        System.out.println("do you want load default data press 0");
//        String filename = sc.nextLine();
//        if(filename.equals("0")){
//            a.LoadData();
//        }
        a.LoginScreen();

    }
}
