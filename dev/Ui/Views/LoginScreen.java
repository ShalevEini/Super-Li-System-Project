package Ui.Views;

import PresentationLayer.Screens.DriverScreen;
import PresentationLayer.Screens.DriverShiftManagerScreen;
import PresentationLayer.Suppliers.SupplierMenu;
import Ui.ViewModel.LoginScreenViewModel;
import PresentationLayer.WorkerMoudle.AuthorityModel;
import Ui.Views.Driver.DriverScreenView;
import Ui.Views.Inventory.InventoryMenu;
import Ui.Views.ShiftManager.ShiftManagerScreenView;
import Ui.Views.ShiftManagerDriver.DriverShiftManager;
import Ui.Views.StoreManager.StoreManagerScreenMenu;
import Ui.Views.Supplier.SupplierMenuView;
import Ui.Views.Worker.WorkerScreen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginScreen {
    private JFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel messageLabel;
    private LoginScreenViewModel loginScreenViewModel;
    private boolean isStoreManager = false;
    private boolean isInventory=false;
    private boolean isSupplier=false;

    public LoginScreen() {
        this.loginScreenViewModel = new LoginScreenViewModel();
        show();
    }

    public void show() {
        frame = new JFrame("Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 220);
        frame.setLayout(new GridLayout(5, 1));

        // Username panel
        JPanel userPanel = new JPanel(new FlowLayout());
        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField(15);
        userPanel.add(userLabel);
        userPanel.add(usernameField);

        // Password panel
        JPanel passPanel = new JPanel(new FlowLayout());
        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField(15);
        passPanel.add(passLabel);
        passPanel.add(passwordField);

        // Message label
        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(this::handleLogin);

        // Add to frame
        frame.add(userPanel);
        frame.add(passPanel);
        frame.add(messageLabel);      // now message is visible
        frame.add(loginButton);

        frame.setLocationRelativeTo(null); // center on screen
        frame.setVisible(true);
    }

    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.equals("-1")) {
            AuthorityModel model = loginScreenViewModel.Login("1", "1");
            frame.dispose();
            new StoreManagerScreenMenu("1");

        } else if (username.equals("-2")) {

            frame.dispose();

            new InventoryMenu();


        }else if (username.equals("-3")) {

            frame.dispose();
            new SupplierMenuView();
        }else {
            AuthorityModel model = loginScreenViewModel.Login(username, password);
            if (model != null) {
                messageLabel.setText("");

                // 🔒 הפוך את החלון ללא נראה לפני שמוחקים
                frame.setVisible(false);
//                frame.dispose();  // 🔥 סוגר את החלון באופן סופי

                WhichScreen(model, username); // פותח את המסך החדש
            } else {
                messageLabel.setText(loginScreenViewModel.isError());
            }
        }




    }

    public void WhichScreen(AuthorityModel e, String id) {
        frame.dispose();

        if(isStoreManager){
            new StoreManagerScreenMenu("1");
        } else if (isInventory) {
            new InventoryMenu();
        } else if (isSupplier) {
            new SupplierMenu();
        } else{
            switch (e) {
                case Worker:
                    new WorkerScreen(id);
                    break;
                case ShiftManager:
                    new ShiftManagerScreenView( id);
                    break;
                case HR:
                    new Ui.Views.HRScreens.MenuScreenHR(id);
                    break;
                case Driver:
                   new DriverScreenView(id);
                   break;
                case DriverAndShiftManager:
                    new DriverShiftManager(id);
                    break;
                case ShipmentManager:
                    new Ui.Views.ShipmentManagerScreens.MenuScreenShipmentManager(id);
                    break;
                default:
                    break;
            }
        }

    }

}
