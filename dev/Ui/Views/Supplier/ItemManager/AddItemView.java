package Ui.Views.Supplier.ItemManager;

import Ui.ViewModel.ItemManager.ItemManagerViewModel;
import Ui.Views.Supplier.SupplierMenuView;
import PresentationLayer.Suppliers.ItemPL;

import javax.swing.*;
import java.awt.*;

public class AddItemView extends JFrame {
    private final ItemManagerViewModel viewModel;

    public AddItemView() {
        this.viewModel = new ItemManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Item");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Components
        JLabel nameLabel = new JLabel("Item Name:");
        JTextField nameField = new JTextField();

        JLabel catalogLabel = new JLabel("Supplier Catalog Number:");
        JTextField catalogField = new JTextField();

        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField();

        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField();

        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");

        // Add components to layout
        add(nameLabel); add(nameField);
        add(catalogLabel); add(catalogField);
        add(supplierIdLabel); add(supplierIdField);
        add(priceLabel); add(priceField);
        add(submitButton); add(backButton);

        // Submit action
        submitButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int catalogNumber = Integer.parseInt(catalogField.getText());
                int supplierId = Integer.parseInt(supplierIdField.getText());
                double price = Double.parseDouble(priceField.getText());

                ItemPL item = viewModel.AddItem(name, catalogNumber, supplierId, price);
                if (item != null) {
                    JOptionPane.showMessageDialog(this, "Item added successfully:\n" + item.toString());
                    dispose();
                    new SupplierMenuView();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add item.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric values.", "Input Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Back action
        backButton.addActionListener(e -> {
            dispose();
            new SupplierMenuView();
        });

        setVisible(true);
    }
}
