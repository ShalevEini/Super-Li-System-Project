package Ui.Views.Supplier.OrderManager;

import Ui.ViewModel.OrderManager.OrderViewModel;
import Ui.Views.Supplier.SupplierMenuView;

import javax.swing.*;
import java.awt.*;

public class AddItemToOrder extends JFrame {
    private final OrderViewModel viewModel;

    public AddItemToOrder() {
        this.viewModel = new OrderViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Item to Order");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Components
        JLabel orderIdLabel = new JLabel("Order ID:");
        JTextField orderIdField = new JTextField();

        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField();

        JLabel catalogNumberLabel = new JLabel("Catalog Number:");
        JTextField catalogNumberField = new JTextField();

        JLabel quantityLabel = new JLabel("Quantity:");
        JTextField quantityField = new JTextField();

        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");

        // Add components
        add(orderIdLabel); add(orderIdField);
        add(supplierIdLabel); add(supplierIdField);
        add(catalogNumberLabel); add(catalogNumberField);
        add(quantityLabel); add(quantityField);
        add(submitButton); add(backButton);

        // Submit action
        submitButton.addActionListener(e -> {
            try {
                int orderId = Integer.parseInt(orderIdField.getText());
                int supplierId = Integer.parseInt(supplierIdField.getText());
                int catalogNumber = Integer.parseInt(catalogNumberField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                boolean success = viewModel.AddItemToOrder(orderId, supplierId, catalogNumber, quantity);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Item added to order successfully.");
                    dispose();
                    new SupplierMenuView();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add item to order.", "Error", JOptionPane.ERROR_MESSAGE);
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
