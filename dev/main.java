
import General.GlobalContext;
import PresentationLayer.Inventory.InventoryMenu;
import PresentationLayer.Screens.AuthorityScreen;
import PresentationLayer.Screens.ManagerScreen;
import PresentationLayer.Screens.ShipmentManagerScreen;
import PresentationLayer.Suppliers.SupplierMenu;
import PresentationLayer.TransportMoulde.BackendControllerTransport;
import PresentationLayer.WorkerMoudle.BackendController;
import Ui.ViewModel.LoginScreenViewModel;
import Ui.Views.HRScreens.MenuScreenHR;
import Ui.Views.LoginScreen;
import Ui.Views.ShipmentManagerScreens.MenuScreenShipmentManager;
import Ui.Views.StoreManager.StoreManagerScreenMenu;
import Ui.Views.Supplier.SupplierMenuView;
import org.reflections.Reflections;

import org.reflections.Reflections;

import java.util.Set;
import java.util.Set;

public class main {
    public static void main(String[] args) {
//        new Ui.Views.Inventory.InventoryMenu();
        GlobalContext.isLogin = true;  // או false לפי ההרשאה
        new LoginScreen();
        if(args[0].equals("CLI")){
            if(args[1].equals("login")){

                AuthorityScreen authorityScreen=new AuthorityScreen();
                GlobalContext.isLogin = true;  // או false לפי ההרשאה

                authorityScreen.LoginScreen();
            }
            LoginScreenViewModel loginScreenViewModel = new LoginScreenViewModel();

            if(args[1].equals("HRManager")){
                loginScreenViewModel.Login("1","1");
                AuthorityScreen screen=new AuthorityScreen();
                screen.HRScreen();
            }
            if(args[1].equals("LogisticsManager")){
                loginScreenViewModel.Login("0","0");
                ShipmentManagerScreen screen=new ShipmentManagerScreen(BackendControllerTransport.getInstance(),BackendController.getInstance(),"0");
                screen.show();
            }
            if(args[1].equals("StoreManager")){
                loginScreenViewModel.Login("1","1");
                ManagerScreen screen=new ManagerScreen();
                screen.show();
            }
            if(args[1].equals("Supplier")){
                new SupplierMenu().start();
            }
            if(args[1].equals("StoreKeeper")){
                new InventoryMenu().start();
            }

        }
        if(args[0].equals("GUI")){
            if(args[1].equals("login")){
                GlobalContext.isLogin = true;  // או false לפי ההרשאה
                new LoginScreen();

            }else {
                LoginScreenViewModel loginScreenViewModel = new LoginScreenViewModel();

                if(args[1].equals("HRManager")){
                    loginScreenViewModel.Login("1","1");
                    new MenuScreenHR("1");
                }
                if(args[1].equals("LogisticsManager")){
                    loginScreenViewModel.Login("0","0");
                    new Ui.Views.ShipmentManagerScreens.MenuScreenShipmentManager("0");
                }
                if(args[1].equals("StoreManager")){
                    loginScreenViewModel.Login("1","1");
                    new StoreManagerScreenMenu("1");
                }
                if(args[1].equals("Supplier")){
                    new SupplierMenuView();
                }
                if(args[1].equals("StoreKeeper")){
                    new Ui.Views.Inventory.InventoryMenu();
                }
            }

        }
//        LoginScreen loginScreen= new LoginScreen();

    }
    public static void test() {

    }
}
