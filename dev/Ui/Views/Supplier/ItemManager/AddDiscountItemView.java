package Ui.Views.Supplier.ItemManager;

import Ui.ViewModel.ItemManager.ItemManagerViewModel;
import Ui.Views.Supplier.SupplierMenuView;

import javax.swing.*;
import java.awt.*;

public class AddDiscountItemView extends JFrame {
    private final ItemManagerViewModel viewModel;

    public AddDiscountItemView() {
        this.viewModel = new ItemManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Discount to Item");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Components
        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField();

        JLabel catalogNumberLabel = new JLabel("Catalog Number:");
        JTextField catalogNumberField = new JTextField();

        JLabel quantityLabel = new JLabel("Quantity for Discount:");
        JTextField quantityField = new JTextField();

        JLabel discountLabel = new JLabel("Discount (e.g. 0.2 = 20%):");
        JTextField discountField = new JTextField();

        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");

        // Add components
        add(supplierIdLabel); add(supplierIdField);
        add(catalogNumberLabel); add(catalogNumberField);
        add(quantityLabel); add(quantityField);
        add(discountLabel); add(discountField);
        add(submitButton); add(backButton);

        // Submit button action
        submitButton.addActionListener(e -> {
            try {
                int supplierId = Integer.parseInt(supplierIdField.getText());
                int catalogNumber = Integer.parseInt(catalogNumberField.getText());
                int quantity = Integer.parseInt(quantityField.getText());
                double discount = Double.parseDouble(discountField.getText());

                if (discount < 0 || discount > 1) {
                    JOptionPane.showMessageDialog(this, "Discount must be between 0 and 1 (e.g., 0.25 for 25%)", "Invalid Input", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                boolean success = viewModel.addDiscountToItem(supplierId, catalogNumber, quantity, discount);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Discount added successfully.");
                    dispose();
                    new SupplierMenuView();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add discount.", "Error", JOptionPane.ERROR_MESSAGE);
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
