package Ui.Views.HRScreens;

import Ui.ViewModel.HRScreenViewModel.AddWorkerRoleScreenViewModel;
import General.LicenseType;
import PresentationLayer.WorkerMoudle.WorkerModel;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddWorkerRoleScreenView {
    private final JFrame frame;
    private final AddWorkerRoleScreenViewModel viewModel;
    private final String hrId;

    private JComboBox<String> workerComboBox;
    private final Map<String, WorkerModel> workerMap = new HashMap<>();

    private JComboBox<String> roleComboBox;
    private JCheckBox licenseA, licenseB, licenseC, licenseD;
    private JScrollPane licensePanel;
    private JLabel messageLabel;

    public AddWorkerRoleScreenView(String hrId) {
        this.hrId = hrId;
        this.viewModel = new AddWorkerRoleScreenViewModel();
        this.frame = new JFrame("Add Role to Worker");
        show();
    }

    private void show() {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 450);
        frame.setLayout(new BorderLayout());

        messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);
        frame.add(messageLabel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Worker ComboBox
        mainPanel.add(new JLabel("Select Worker:"));
        workerComboBox = new JComboBox<>();
        populateWorkerComboBox();
        mainPanel.add(workerComboBox);

        // Role ComboBox
        mainPanel.add(new JLabel("Select Role:"));
        roleComboBox = new JComboBox<>();
        roleComboBox.setEnabled(false);
        mainPanel.add(roleComboBox);

        // License checkboxes
        JPanel licenseInnerPanel = new JPanel();
        licenseInnerPanel.setLayout(new BoxLayout(licenseInnerPanel, BoxLayout.Y_AXIS));
        licenseA = new JCheckBox("A");
        licenseB = new JCheckBox("B");
        licenseC = new JCheckBox("C");
        licenseD = new JCheckBox("D");
        licenseInnerPanel.add(licenseA);
        licenseInnerPanel.add(licenseB);
        licenseInnerPanel.add(licenseC);
        licenseInnerPanel.add(licenseD);

        JPanel licenseContainer = new JPanel(new BorderLayout());
        licenseContainer.setBorder(BorderFactory.createTitledBorder("Select Licenses"));
        licenseContainer.add(licenseInnerPanel, BorderLayout.NORTH);

        licensePanel = new JScrollPane(licenseContainer);
        licensePanel.setPreferredSize(new Dimension(200, 100));
        licensePanel.setVisible(false);

        mainPanel.add(new JLabel("")); // Spacer
        mainPanel.add(licensePanel);

        // Buttons
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(hrId);
        });

        JButton addButton = new JButton("Add Role");
        addButton.addActionListener(e -> handleAddRole());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(addButton);

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Events
        workerComboBox.addActionListener(e -> loadRolesForSelectedWorker());
        roleComboBox.addActionListener(e -> {
            String selected = (String) roleComboBox.getSelectedItem();
            if (selected != null && selected.equalsIgnoreCase("Transport worker")) {
                licensePanel.setVisible(true);
            } else {
                licensePanel.setVisible(false);
                licenseA.setSelected(false);
                licenseB.setSelected(false);
                licenseC.setSelected(false);
                licenseD.setSelected(false);
            }
        });
    }

    private void populateWorkerComboBox() {
        List<WorkerModel> workers = viewModel.getAllTheWorker();
        workerMap.clear();
        workerComboBox.removeAllItems();

        if (workers != null) {
            for (WorkerModel worker : workers) {
                String display = worker.getId() + " - " + worker.getName();
                workerComboBox.addItem(display);
                workerMap.put(display, worker);
            }
        }
    }

    private void loadRolesForSelectedWorker() {
        String key = (String) workerComboBox.getSelectedItem();
        WorkerModel selected = workerMap.get(key);
        roleComboBox.removeAllItems();

        if (selected == null) {
            roleComboBox.setEnabled(false);
            return;
        }

        List<String> availableRoles = viewModel.getAllTheRoles(selected.getId());
        if (availableRoles != null && !availableRoles.isEmpty()) {
            for (String role : availableRoles) {
                roleComboBox.addItem(role);
            }
            roleComboBox.setEnabled(true);
            messageLabel.setText("");
        } else {
            roleComboBox.setEnabled(false);
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Worker has all roles.");
        }
    }

    private void handleAddRole() {
        String key = (String) workerComboBox.getSelectedItem();
        WorkerModel selectedWorker = workerMap.get(key);
        String selectedRole = (String) roleComboBox.getSelectedItem();

        if (selectedWorker == null || selectedRole == null) {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Please select worker and role.");
            return;
        }

        List<LicenseType> licenses = new ArrayList<>();
        if (selectedRole.equalsIgnoreCase("Transport worker")) {
            if (licenseA.isSelected()) licenses.add(LicenseType.A);
            if (licenseB.isSelected()) licenses.add(LicenseType.B);
            if (licenseC.isSelected()) licenses.add(LicenseType.C);
            if (licenseD.isSelected()) licenses.add(LicenseType.D);
        }

        WorkerModel result = viewModel.AddWorkerRole(selectedWorker.getId(), selectedRole, licenses);
        if (result != null) {
            messageLabel.setForeground(new Color(0, 128, 0));
            messageLabel.setText("Role added successfully.");
            frame.dispose();
            new MenuScreenHR(hrId);
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Failed to add role.");
        }
    }
}
