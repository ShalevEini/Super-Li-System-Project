package Ui.Views.ShipmentManagerScreens;

import General.GlobalContext;
import Ui.ViewModel.HRScreenViewModel.MenuScreenHRViewModel;
import Ui.Views.LoginScreen;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Ui.Views.ShipmentManagerScreens.AddTrasport.AddTransportDateAndTypeScreenView;

import javax.swing.*;
import java.awt.*;

public class MenuScreenShipmentManager {
    private final JFrame frame;
    private final MenuScreenHRViewModel menuScreenHRViewModel;
    private JLabel messageLabel;
    private final String id;

    public MenuScreenShipmentManager(String id) {
        this.id = id;
        this.menuScreenHRViewModel = new MenuScreenHRViewModel(id);
        this.frame = new JFrame("Shipment Manager Menu");
        buildUI();
    }

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 800);
        frame.setLayout(new BorderLayout());

        // Top panel (logout + message)
        JPanel topPanel = new JPanel(new BorderLayout());
        if(GlobalContext.isLogin){
            JButton logoutButton = new JButton("Logout");
            logoutButton.addActionListener(e -> handleLogout());

            JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            leftPanel.add(logoutButton);
            topPanel.add(leftPanel, BorderLayout.WEST);
        }


        messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        messageLabel.setForeground(Color.RED);
        topPanel.add(messageLabel, BorderLayout.EAST);

        frame.add(topPanel, BorderLayout.NORTH);

        // Center: card menu
        JPanel cardContainer = new JPanel();
        cardContainer.setLayout(new BoxLayout(cardContainer, BoxLayout.Y_AXIS));
        cardContainer.setBackground(Color.decode("#F5F5F5"));

        String[] actions = {
                "Create Shipments",
                "Remove Shipment",
                "Add Truck",
                "Remove Truck",
                "Add Site",
                "Remove Site",
                "Add Item",
                "Remove Item",
                "View Shipments Completed",
                "Find Transport",
                "Add Item from Transport",
                "Remove Item from Transport",
                "Change Driver",
                "Change Truck",
                "View Shipments Not Completed",
                "Get All Trucks",
                "Get All Sites",
                "Get All Items",
                "Get All Drivers"
        };

        for (int i = 0; i < actions.length; i++) {
            cardContainer.add(createCard(i + 2, actions[i]));
            cardContainer.add(Box.createVerticalStrut(10));
        }

        JScrollPane scrollPane = new JScrollPane(cardContainer);
        scrollPane.setBorder(null);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel createCard(int number, String text) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(500, 60));
        card.setMaximumSize(new Dimension(Short.MAX_VALUE, 60));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel icon = new JLabel(UIManager.getIcon("OptionPane.informationIcon"));
        icon.setPreferredSize(new Dimension(40, 40));
        card.add(icon, BorderLayout.WEST);

        JLabel label = new JLabel(number + ". " + text);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        card.add(label, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                handleAction(number);
            }
        });

        return card;
    }

    private void handleLogout() {
        WorkerModel workerModel = menuScreenHRViewModel.logout();

        if (workerModel != null) {
            messageLabel.setForeground(new Color(0, 128, 0));
            messageLabel.setText("Logged out successfully.");
            frame.dispose();
            new LoginScreen();
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Logout failed. Please try again.");
        }
    }

    private void handleAction(int actionNumber) {
        frame.dispose();

        switch (actionNumber) {
            case 2:
                new AddTransportDateAndTypeScreenView(id);
                break;
            case 3:
                new RemoveTransportScreenView(id);
                System.out.println("Selected action: Remove Shipment");
                break;
            case 4:
                new AddItemTruckSiteScreenView(id,1);
                System.out.println("Selected action: Add Truck");
                break;
            case 5:
                new AddItemTruckSiteScreenView(id,2);
                System.out.println("Selected action: Remove Truck");
                break;
            case 6:
                new AddItemTruckSiteScreenView(id,5);
                System.out.println("Selected action: Add Site");
                break;
            case 7:
                new AddItemTruckSiteScreenView(id,6);
                System.out.println("Selected action: Remove Site");
                break;
            case 8:
                new AddItemTruckSiteScreenView(id,3);
                System.out.println("Selected action: Add Item");
                break;
            case 9:
                new AddItemTruckSiteScreenView(id,4);
                System.out.println("Selected action: Remove Item");
                break;
            case 10:
                new ShowTransportScreenView(id, 1,1);
                System.out.println("Selected action: View Shipments Completed");
                break;
            case 11:
                new ShowTransportScreenView(id, 3,1);
                System.out.println("Selected action: Find Transport");
                break;
            case 12:
                new AddRemoveItemScreenView(id, 1);
                System.out.println("Selected action: Add Item from Transport");
                break;
            case 13:
                new AddRemoveItemScreenView(id, 2);

                System.out.println("Selected action: Remove Item from Transport");
                break;
            case 14:
                new ChangeDriverScreenView(id);
                System.out.println("Selected action: Change Driver");
                break;
            case 15:
                new ChangeTruckScreenView(id);
                System.out.println("Selected action: Change Truck");
                break;
            case 16:
                new ShowTransportScreenView(id, 2,1);
                System.out.println("Selected action: View Shipments Not Completed");
                break;
            case 17:
                new ShowAllTheSiteDriverTruckItemScreenView(id, "trucks",1);
                System.out.println("Selected action: Get All Trucks");
                break;
            case 18:
                new ShowAllTheSiteDriverTruckItemScreenView(id, "sites",1);
                System.out.println("Selected action: Get All Sites");
                break;
            case 19:
                new ShowAllTheSiteDriverTruckItemScreenView(id, "items",1);
                System.out.println("Selected action: Get All Items");
                break;
            case 20:
                new ShowAllTheSiteDriverTruckItemScreenView(id, "drivers",1);
                System.out.println("Selected action: Get All Drivers");
                break;
            default:
                System.out.println("Invalid action number: " + actionNumber);
                break;
        }
    }
}