package Ui.Views.Supplier.ItemManager;

import Ui.ViewModel.ItemManager.ItemManagerViewModel;
import PresentationLayer.Suppliers.ItemPL;
import Ui.Views.Supplier.SupplierMenuView;

import javax.swing.*;
import java.awt.*;

public class RemoveItem extends JFrame {
    private final ItemManagerViewModel viewModel;

    public RemoveItem() {
        this.viewModel = new ItemManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Remove Item");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        // Components
        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField();

        JLabel catalogLabel = new JLabel("Catalog Number:");
        JTextField catalogField = new JTextField();

        JButton removeButton = new JButton("Remove");
        JButton backButton = new JButton("Back");

        // Add components
        add(supplierIdLabel); add(supplierIdField);
        add(catalogLabel); add(catalogField);
        add(removeButton); add(backButton);

        // Remove button action
        removeButton.addActionListener(e -> {
            try {
                int supplierId = Integer.parseInt(supplierIdField.getText());
                int catalogNumber = Integer.parseInt(catalogField.getText());

                ItemPL removedItem = viewModel.RemoveItem(supplierId, catalogNumber);
                if (removedItem != null) {
                    JOptionPane.showMessageDialog(this, "Item removed successfully:\n" + removedItem.toString());
                    dispose();
                    new SupplierMenuView();
                } else {
                    JOptionPane.showMessageDialog(this, "Item not found or could not be removed.", "Error", JOptionPane.ERROR_MESSAGE);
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
