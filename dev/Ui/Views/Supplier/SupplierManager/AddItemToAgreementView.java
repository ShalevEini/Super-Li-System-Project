package Ui.Views.Supplier.SupplierManager;

import Ui.ViewModel.Supplier.SupplierViewModel;
import Ui.Views.Supplier.SupplierMenuView;

import javax.swing.*;
import java.awt.*;

public class AddItemToAgreementView extends JFrame {
    private final SupplierViewModel viewModel;

    public AddItemToAgreementView() {
        this.viewModel = new SupplierViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Item to Agreement");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Components
        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField();

        JLabel agreementIdLabel = new JLabel("Agreement ID:");
        JTextField agreementIdField = new JTextField();

        JLabel catalogNumberLabel = new JLabel("Catalog Number:");
        JTextField catalogNumberField = new JTextField();

        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");

        // Add components to frame
        add(supplierIdLabel); add(supplierIdField);
        add(agreementIdLabel); add(agreementIdField);
        add(catalogNumberLabel); add(catalogNumberField);
        add(submitButton); add(backButton);

        // Submit button action
        submitButton.addActionListener(e -> {
            try {
                int supplierId = Integer.parseInt(supplierIdField.getText());
                int agreementId = Integer.parseInt(agreementIdField.getText());
                int catalogNumber = Integer.parseInt(catalogNumberField.getText());

                boolean success = viewModel.AddItemToAgreement(supplierId, agreementId, catalogNumber);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Item added to agreement successfully.");
                    dispose();
                    new SupplierMenuView();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add item to agreement.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric values.", "Input Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Back button action
        backButton.addActionListener(e -> {
            dispose();
            new SupplierMenuView();
        });

        setVisible(true);
    }
}
