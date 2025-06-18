package Ui.Views.Supplier.SupplierManager;

import Ui.ViewModel.Supplier.SupplierViewModel;
import Ui.Views.Supplier.SupplierMenuView;
import Utils.Suppliers.DeliveryMethod;

import javax.swing.*;
import java.awt.*;

public class AddSupplierScreen extends JFrame {
    private final SupplierViewModel viewModel;

    public AddSupplierScreen() {
        this.viewModel = new SupplierViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Supplier");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Layout
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Components
        JLabel idLabel = new JLabel("Supplier ID:");
        JTextField idField = new JTextField();

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel bankLabel = new JLabel("Bank Account:");
        JTextField bankField = new JTextField();

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();

        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField();

        JLabel deliveryLabel = new JLabel("Delivery Method:");
        JComboBox<DeliveryMethod> deliveryBox = new JComboBox<>(DeliveryMethod.values());

        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");

        // Add fields to panel
        int row = 0;
        panelAdd(panel, gbc, idLabel, idField, row++);
        panelAdd(panel, gbc, nameLabel, nameField, row++);
        panelAdd(panel, gbc, phoneLabel, phoneField, row++);
        panelAdd(panel, gbc, emailLabel, emailField, row++);
        panelAdd(panel, gbc, bankLabel, bankField, row++);
        panelAdd(panel, gbc, deliveryLabel, deliveryBox, row++);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(submitButton, gbc);

        gbc.gridx = 1;
        panel.add(backButton, gbc);

        add(panel);

        // Submit Action
        submitButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String name = nameField.getText().trim();
                String bank = bankField.getText().trim();
                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();
                DeliveryMethod method = (DeliveryMethod) deliveryBox.getSelectedItem();

                if (viewModel.AddSupplier(id, name, bank, method, email, phone) != null) {
                    dispose();
                    new SupplierMenuView();
                } else {
                    showError("Could not add supplier.");
                }
            } catch (NumberFormatException ex) {
                showError("Invalid ID. Please enter a number.");
            }
        });

        // Back Action
        backButton.addActionListener(e -> {
            dispose();
            new SupplierMenuView();
        });

        setVisible(true);
    }

    private void panelAdd(JPanel panel, GridBagConstraints gbc, JComponent label, JComponent field, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(label, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, "Error: " + message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
