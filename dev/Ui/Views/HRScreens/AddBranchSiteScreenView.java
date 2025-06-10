package Ui.Views.HRScreens;

import Ui.ViewModel.HRScreenViewModel.AddBranchSiteScreenViewModel;
import PresentationLayer.TransportMoulde.SiteModel;
import PresentationLayer.WorkerMoudle.BranchModel;

import javax.swing.*;
import java.awt.*;

public class AddBranchSiteScreenView {
    private final JFrame frame;
    private final AddBranchSiteScreenViewModel viewModel;
    private final String hrId;

    private JTextField nameField, addressField, phoneField, contactPersonField;
    private JLabel messageLabel;

    public AddBranchSiteScreenView(String hrId) {
        this.hrId = hrId;
        this.viewModel = new AddBranchSiteScreenViewModel();
        this.frame = new JFrame("Add Branch and Site");
        show();
    }

    private void show() {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);
        frame.add(messageLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        nameField = new JTextField();
        addressField = new JTextField();
        phoneField = new JTextField();
        contactPersonField = new JTextField();

        formPanel.add(new JLabel("Branch Name:")); formPanel.add(nameField);
        formPanel.add(new JLabel("Address:")); formPanel.add(addressField);
        formPanel.add(new JLabel("Phone Number:")); formPanel.add(phoneField);
        formPanel.add(new JLabel("Contact Person:")); formPanel.add(contactPersonField);

        // Buttons
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(hrId);
        });

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> handleAdd());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(addButton);

        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleAdd() {
        String name = nameField.getText().trim();
        String address = addressField.getText().trim();
        String phone = phoneField.getText().trim();
        String contact = contactPersonField.getText().trim();

        if (name.isEmpty() || address.isEmpty() || phone.isEmpty() || contact.isEmpty()) {
            messageLabel.setText("All fields are required.");
            return;
        }

        BranchModel branch = viewModel.addBranch(name, address);
        SiteModel site = viewModel.addSite(address, phone, contact);

        if (branch != null && site != null) {
            messageLabel.setForeground(new Color(0, 128, 0));
            messageLabel.setText("Branch and Site added successfully.");
            frame.dispose();
            new MenuScreenHR(hrId);
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Failed to add Branch or Site.");
        }
    }
}
