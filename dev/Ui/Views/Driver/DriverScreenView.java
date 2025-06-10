package Ui.Views.Driver;

import Ui.ViewModel.GetTextOfThePdf;
import Ui.ViewModel.WorkerPakcage.WorkerViewModel;
import Ui.Views.LoginScreen;
import Ui.Views.WorkersScreens.AddInlayScreenView;
import Ui.Views.WorkersScreens.ShowAllTransportScreenView;
import Ui.Views.WorkersScreens.ViewMyShift;

import javax.swing.*;
import java.awt.*;

public class DriverScreenView {
    private final JFrame frame;
    private final String driverId;

    public DriverScreenView(String driverId) {
        this.driverId = driverId;
        this.frame = new JFrame("Driver Menu");
        buildUI();
    }

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Driver Menu", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(titleLabel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));

        String[] actions = {
                "View Future Shipments",
                "View Completed Shipments",
                "Add Inlay",
                "View My Shift",
                "Exit"
        };

        for (int i = 0; i < actions.length; i++) {
            menuPanel.add(createCard(i + 1, actions[i]));
            menuPanel.add(Box.createVerticalStrut(10));
        }

        JScrollPane scrollPane = new JScrollPane(menuPanel);
        scrollPane.setBorder(null);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel createCard(int number, String text) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(400, 50));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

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

    private void handleAction(int actionNumber) {
        frame.dispose();  // סגירת החלון הנוכחי
        switch (actionNumber) {
            case 1:
                new ShowAllTransportScreenView(driverId, 1,"Shift manager and Driver");
                System.out.println("Viewing future shipments for driver: " + driverId);
                break;
            case 2:
                new ShowAllTransportScreenView(driverId, 2,"Shift manager and Driver");
                System.out.println("Viewing completed shipments for driver: " + driverId);
                break;
            case 3:
                new AddInlayScreenView(driverId,"Driver");
                System.out.println("Adding inlay for driver: " + driverId);
                break;
            case 4:
                new ViewMyShift(driverId,"Driver");
                System.out.println("Viewing shift for driver: " + driverId);
                break;
            case 5:
                new WorkerViewModel().logout(driverId);
                new LoginScreen();
                break;
            default:
                JOptionPane.showMessageDialog(null, "Invalid action", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
