package Ui.Views.HRScreens;

import Ui.ViewModel.HRScreenViewModel.AddRoleScreenViewModel;
import PresentationLayer.WorkerMoudle.RoleModel;

import javax.swing.*;
import java.awt.*;

public class AddRoleScreenView {
    private final JFrame frame;
    private final AddRoleScreenViewModel viewModel;
    private final String hrId;

    private JTextField roleField;
    private JLabel messageLabel;

    public AddRoleScreenView(String hrId) {
        this.hrId = hrId;
        this.viewModel = new AddRoleScreenViewModel();
        this.frame = new JFrame("Add New Role");
        show();
    }

    private void show() {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLayout(new BorderLayout());

        messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);
        frame.add(messageLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        roleField = new JTextField();
        formPanel.add(new JLabel("Role Name:"));
        formPanel.add(roleField);

        // Buttons
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(hrId);
        });

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> handleAddRole());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(addButton);

        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleAddRole() {
        String roleName = roleField.getText().trim();
        if (roleName.isEmpty()) {
            messageLabel.setText("Please enter a role name.");
            return;
        }

        RoleModel addedRole = viewModel.addRole(roleName);
        if (addedRole != null) {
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
