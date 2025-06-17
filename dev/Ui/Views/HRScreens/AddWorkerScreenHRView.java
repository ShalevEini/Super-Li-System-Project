package Ui.Views.HRScreens;

import Ui.ViewModel.HRScreenViewModel.AddWorkerScreenHRViewModel;
import PresentationLayer.WorkerMoudle.RoleModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import PresentationLayer.WorkerMoudle.BranchModel;
import General.LicenseType;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AddWorkerScreenHRView {
    private final JFrame frame;
    private final AddWorkerScreenHRViewModel viewModel;
    private JLabel messageLabel;
    private final List<JCheckBox> roleCheckBoxes = new ArrayList<>();
    private JCheckBox licenseA, licenseB, licenseC, licenseD;
    private JPanel licensePanel;
    private final String id;
    private JTextField idField, nameField, bankNameField, bankBranchField, bankNumberField, salaryField, termsField;
    private JPasswordField passwordField;
    private JComboBox<String> branchComboBox;

    public AddWorkerScreenHRView(String hrId) {
        this.viewModel = new AddWorkerScreenHRViewModel();
        this.frame = new JFrame("Add Worker");
        this.id = hrId;
        show();
    }

    private void show() {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);
        frame.add(messageLabel, BorderLayout.NORTH);

        // Left Panel – Worker Details
        JPanel leftPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Worker Details"));

        idField = new JTextField();
        nameField = new JTextField();
        bankNameField = new JTextField();
        bankBranchField = new JTextField();
        bankNumberField = new JTextField();
        salaryField = new JTextField();
        termsField = new JTextField();
        passwordField = new JPasswordField();
        branchComboBox = new JComboBox<>();

        List<BranchModel> branches = viewModel.getAllTheBranches();
        if (branches != null) {
            for (BranchModel branch : branches) {
                branchComboBox.addItem(branch.getBranchName());
            }
        }

        leftPanel.add(new JLabel("ID:")); leftPanel.add(idField);
        leftPanel.add(new JLabel("Name:")); leftPanel.add(nameField);
        leftPanel.add(new JLabel("Branch:")); leftPanel.add(branchComboBox);
        leftPanel.add(new JLabel("Bank Name:")); leftPanel.add(bankNameField);
        leftPanel.add(new JLabel("Bank Branch:")); leftPanel.add(bankBranchField);
        leftPanel.add(new JLabel("Bank Number:")); leftPanel.add(bankNumberField);
        leftPanel.add(new JLabel("Salary:")); leftPanel.add(salaryField);
        leftPanel.add(new JLabel("Terms:")); leftPanel.add(termsField);
        leftPanel.add(new JLabel("Password:")); leftPanel.add(passwordField);

        // Right Panel – Roles and Licenses
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Roles and Licenses"));

        JPanel rolePanel = new JPanel();
        rolePanel.setLayout(new BoxLayout(rolePanel, BoxLayout.Y_AXIS));
        rolePanel.setBorder(BorderFactory.createTitledBorder("Select Roles"));

        List<RoleModel> allRoles = viewModel.getAllTheRoles();
        if (allRoles != null) {
            for (RoleModel role : allRoles) {
                String roleName = role.getRoleName();
                if (roleName.equalsIgnoreCase("HR") || roleName.equalsIgnoreCase("Shipment Manager")) {
                    continue;
                }

                JCheckBox checkBox = new JCheckBox(roleName);
                roleCheckBoxes.add(checkBox);
                rolePanel.add(checkBox);

                if (roleName.equalsIgnoreCase("Transport worker")) {
                    checkBox.addActionListener(e -> {
                        boolean selected = checkBox.isSelected();
                        licensePanel.setVisible(selected);
                        if (!selected) {
                            licenseA.setSelected(false);
                            licenseB.setSelected(false);
                            licenseC.setSelected(false);
                            licenseD.setSelected(false);
                        }
                    });
                }
            }
        }

        JScrollPane roleScroll = new JScrollPane(rolePanel);
        roleScroll.setPreferredSize(new Dimension(300, 150));
        rightPanel.add(roleScroll);

        // License Panel
        licensePanel = new JPanel();
        licensePanel.setLayout(new BoxLayout(licensePanel, BoxLayout.Y_AXIS));
        licenseA = new JCheckBox("A");
        licenseB = new JCheckBox("B");
        licenseC = new JCheckBox("C");
        licenseD = new JCheckBox("D");
        licensePanel.add(licenseA);
        licensePanel.add(licenseB);
        licensePanel.add(licenseC);
        licensePanel.add(licenseD);
        licensePanel.setVisible(false);
        rightPanel.add(licensePanel);

        // Combine Panels
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);

        // Buttons
        JButton addButton = new JButton("Add Worker");
        addButton.addActionListener(e -> handleAddWorker());

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(id);
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(addButton);

        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleAddWorker() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            String branch = (String) branchComboBox.getSelectedItem();
            String bankName = bankNameField.getText();
            String bankBranch = bankBranchField.getText();
            String bankNumber = bankNumberField.getText();
            double salary = Double.parseDouble(salaryField.getText());
            String terms = termsField.getText();
            String password = new String(passwordField.getPassword());

            List<String> selectedRoles = new ArrayList<>();
            for (JCheckBox cb : roleCheckBoxes) {
                if (cb.isSelected()) selectedRoles.add(cb.getText());
            }

            List<LicenseType> selectedLicenses = new ArrayList<>();
            if (licenseA.isSelected()) selectedLicenses.add(LicenseType.A);
            if (licenseB.isSelected()) selectedLicenses.add(LicenseType.B);
            if (licenseC.isSelected()) selectedLicenses.add(LicenseType.C);
            if (licenseD.isSelected()) selectedLicenses.add(LicenseType.D);

            WorkerModel addedWorker = viewModel.AddWorker(id, name, branch, bankName,
                    bankBranch, bankNumber, salary, terms, selectedRoles, password, selectedLicenses);

            if (addedWorker != null) {
                messageLabel.setForeground(new Color(0, 128, 0));
                messageLabel.setText("Worker added successfully.");
                frame.dispose();
                new MenuScreenHR(id);
            } else {
                messageLabel.setForeground(Color.RED);
                messageLabel.setText("Failed to add worker.");
            }

        } catch (NumberFormatException ex) {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Invalid salary input.");
        }
    }
}
