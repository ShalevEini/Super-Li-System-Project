package Ui.Views.HRScreens;

import General.GlobalContext;
import Ui.ViewModel.HRScreenViewModel.MenuScreenHRViewModel;
import Ui.Views.LoginScreen;
import PresentationLayer.WorkerMoudle.WorkerModel;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MenuScreenHR {
    private final JFrame frame;
    private final MenuScreenHRViewModel menuScreenHRViewModel;
    private JLabel messageLabel;
    private String id;

    public MenuScreenHR(String id) {
        this.id = id;
        this.menuScreenHRViewModel = new MenuScreenHRViewModel(id);
        this.frame = new JFrame("HR Menu");
        buildUI();
    }

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 800);
        frame.setLayout(new BorderLayout());

        // Top panel (logout + message)
        JPanel topPanel = new JPanel(new BorderLayout());
        if(GlobalContext.isLogin) {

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
                "See Worker Details",
                "Add Worker",
                "Remove Worker",
                "Add Role to Worker",
                "Add New Role",
                "Add New Branch",
                "Switch Workers (After shift assigned)",
                "Assign Workers to Shift (Before assigned)",
                "Edit the shift after Submit",
                "Delete Shift",
                "Add New Shift",
                "View Specific Shift",
                "Show All Shifts",
                "Show All Branches",
                "Show All Roles",
                "Add inlay",
        };

        for (int i = 0; i < actions.length; i++) {
            cardContainer.add(createCard(i + 2, actions[i]));
            cardContainer.add(Box.createVerticalStrut(10)); // spacing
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

        // Icon (placeholder)
        JLabel icon = new JLabel(UIManager.getIcon("OptionPane.informationIcon"));
        icon.setPreferredSize(new Dimension(40, 40));
        card.add(icon, BorderLayout.WEST);

        // Text
        JLabel label = new JLabel(number + ". " + text);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        card.add(label, BorderLayout.CENTER);

        // Click action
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
            messageLabel.setForeground(new Color(0, 128, 0)); // green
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
            new SeeWorkerDetailsScreenHR(workers, id,1);
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Logout failed. Please try again.");
        }
    }

    private void handleAction(int actionNumber) {
        switch (actionNumber) {
            case 2:
                handleActionSeeWorkerDetails();
                break;
            case 3:
                frame.dispose();
                new AddWorkerScreenHRView(id);
                break;
            case 4:
                frame.dispose();
                new FireWorkerScreenHRView(id);
                break;
            case 5:
                frame.dispose();
                new AddWorkerRoleScreenView(id);
                break;
            case 6:
                frame.dispose();
                new AddRoleScreenView(id);
                break;
            case 7:
                frame.dispose();
                new AddBranchSiteScreenView(id);
                break;
            case 8:
                frame.dispose();
                new SwitchWorkerShiftsScreenView(id);
                break;
            case 9:
                frame.dispose();
                new WhichShiftScreenView(id);
                break;
            case 10:
                frame.dispose();
                new WhichShiftToEditScreenView(id);
                break;
            case 11:
                frame.dispose();
                new DeleteShiftScreenView(id);
                break;
            case 12:
                frame.dispose();
                new AddShiftScreenView(id);
                break;
            case 13:
                frame.dispose();
                new ShiftDetailsView(id);
                break;
            case 14:
                frame.dispose();
                new ViewAllTheDetailView(id, 1,1);
                break;
            case 15:
                frame.dispose();
                new ViewAllTheDetailView(id, 2,1);
                break;
            case 16:
                frame.dispose();
                new ViewAllTheDetailView(id, 3,1);
                break;
            case 17:
                frame.dispose();
                new AddinlayScreenForWorker().setVisible(true);
                break;
            default:
                System.out.println("Invalid action number.");
        }
    }

}
