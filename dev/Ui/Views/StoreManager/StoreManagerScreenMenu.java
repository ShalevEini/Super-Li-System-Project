package Ui.Views.StoreManager;

import General.GlobalContext;
import PresentationLayer.WorkerMoudle.BackendController;
import Ui.ViewModel.GetTextOfThePdf;
import Ui.ViewModel.HRScreenViewModel.MenuScreenHRViewModel;
import Ui.Views.HRScreens.SeeWorkerDetailsScreenHR;
import Ui.Views.HRScreens.ViewAllTheDetailView;
import Ui.Views.LoginScreen;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Ui.Views.ShipmentManagerScreens.ShowAllTheSiteDriverTruckItemScreenView;
import Ui.Views.ShipmentManagerScreens.ShowTransportScreenView;
import Ui.Views.Supplier.ShowDataScreen;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StoreManagerScreenMenu {
    private final JFrame frame;
    private final MenuScreenHRViewModel menuScreenHRViewModel;
    private JLabel messageLabel;
    private final String id;

    public StoreManagerScreenMenu(String id) {
        this.id = id;
        this.menuScreenHRViewModel = new MenuScreenHRViewModel(id);
        this.frame = new JFrame("Store Manager Menu");
        buildUI();
    }

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 800);
        frame.setLayout(new BorderLayout());

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());

//        JButton logoutButton = new JButton("Logout");
//        logoutButton.addActionListener(e -> handleLogout());

//        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
//        leftPanel.add(logoutButton);
//        topPanel.add(leftPanel, BorderLayout.WEST);

        messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        messageLabel.setForeground(Color.RED);
        topPanel.add(messageLabel, BorderLayout.EAST);

        frame.add(topPanel, BorderLayout.NORTH);

        // Center panel with action cards
        JPanel cardContainer = new JPanel();
        cardContainer.setLayout(new BoxLayout(cardContainer, BoxLayout.Y_AXIS));
        cardContainer.setBackground(Color.decode("#F5F5F5"));

        String[] actions = {
                "1. View Shipments Completed",
                "2. Find Transport",
                "3. View Shipments Not Completed",
                "4. Get All Trucks",
                "5. Get All Sites",
                "6. Get All Items",
                "7. Get All Drivers",
                "8. Show All Shifts",
                "9. Show All Branches",
                "10. Show All Roles",
                "11. See Worker Details",
                "12. Create pdf of data",
                "13. Show Supplier",
                "14. Show All Orders",
                "15. Show All Items",
                "16. Show All The Items",
                "17. Show All The Categories",
                "18. Show All The Defected items",
                "19. Logout"
        };

        for (int i = 0; i < actions.length; i++) {
            cardContainer.add(createCard(i + 1, actions[i]));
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
    public void handleActionSeeWorkerDetails() {
        List<WorkerModel> workers = menuScreenHRViewModel.SeeWorkerDetails();

        if (workers != null) {
            messageLabel.setForeground(new Color(0, 128, 0)); // green
            messageLabel.setText("Logged out successfully.");
            frame.dispose();
            new SeeWorkerDetailsScreenHR(workers, id,2);
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Logout failed. Please try again.");
        }
    }
    private void handleDownloadPdfAction() {
        GetTextOfThePdf getTextOfThePdf=new GetTextOfThePdf();
        String sampleText=getTextOfThePdf.buildPdfText();
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save PDF");
        fileChooser.setSelectedFile(new java.io.File("example.pdf"));

        int userSelection = fileChooser.showSaveDialog(frame);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            try {
                com.itextpdf.text.Document document = new com.itextpdf.text.Document();
                com.itextpdf.text.pdf.PdfWriter.getInstance(document, new java.io.FileOutputStream(fileToSave));
                document.open();
                document.add(new com.itextpdf.text.Paragraph(sampleText));
                document.close();

                JOptionPane.showMessageDialog(frame, "PDF saved successfully:\n" + fileToSave.getAbsolutePath());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Error creating PDF:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleAction(int actionNumber) {
        frame.dispose();
        switch (actionNumber) {
            case 1:
                new ShowTransportScreenView(id, 1, 2);
                break;
            case 2:
                new ShowTransportScreenView(id, 3, 2);
                break;
            case 3:
                new ShowTransportScreenView(id, 2, 2);
                break;
            case 4:
                new ShowAllTheSiteDriverTruckItemScreenView(id, "trucks", 2);
                break;
            case 5:
                new ShowAllTheSiteDriverTruckItemScreenView(id, "sites", 2);
                break;
            case 6:
                new ShowAllTheSiteDriverTruckItemScreenView(id, "items", 2);
                break;
            case 7:
                new ShowAllTheSiteDriverTruckItemScreenView(id, "drivers", 2);
                break;
            case 8:
                new ViewAllTheDetailView(id, 1, 2);
                break;
            case 9:
                new ViewAllTheDetailView(id, 2, 2);
                break;
            case 10:
                new ViewAllTheDetailView(id, 3, 2);
                break;
            case 11:
                handleActionSeeWorkerDetails();
                break;
            case 12:
                handleDownloadPdfAction();
                new StoreManagerScreenMenu("1");
                break;
            case 13:
                new ShowDataScreen("supplier",1);

                break;
            case 14:
                new ShowDataScreen("order",1);

                break;
            case 15:
                new ShowDataScreen("item",1);
                break;
            case 16:
                new Ui.Views.Inventory.ShowDataScreen("items",0);
                break;
            case 17:
                new Ui.Views.Inventory.ShowDataScreen("categories",0);
                break;
            case 18:
                new Ui.Views.Inventory.ShowDataScreen("defects",0);
                break;
            case 19 :
                if(GlobalContext.isLogin){
                    BackendController.getInstance().logout("1");
                    new LoginScreen();
                }else{
                    new StoreManagerScreenMenu("1");
                }
                break;
            default:
                JOptionPane.showMessageDialog(frame, "Invalid action number: " + actionNumber, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
