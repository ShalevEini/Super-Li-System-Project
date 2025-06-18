package Ui.Views.Supplier.SupplierManager;

import Ui.ViewModel.Supplier.SupplierViewModel;
import Ui.Views.Supplier.SupplierMenuView;
import PresentationLayer.Suppliers.SupplierPL;

import javax.swing.*;
import java.awt.*;

public class RemoveScreen extends JFrame {
    private final SupplierViewModel viewModel;

    public RemoveScreen() {
        this.viewModel = new SupplierViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Remove Supplier");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        // Components
        JLabel idLabel = new JLabel("Supplier ID:");
        JTextField idField = new JTextField();

        JButton removeButton = new JButton("Remove");
        JButton backButton = new JButton("Back");

        JLabel resultLabel = new JLabel("");

        // Remove button action
        removeButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                SupplierPL removed = viewModel.RemoveSupplier(id);
                if (removed != null) {
                    JOptionPane.showMessageDialog(this, "Supplier removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    new SupplierMenuView();
                } else {
                    JOptionPane.showMessageDialog(this, "Supplier not found or could not be removed.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format. Please enter a number.", "Input Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Back button action
        backButton.addActionListener(e -> {
            dispose();
            new SupplierMenuView();
        });

        // Add components
        add(idLabel); add(idField);
        add(removeButton); add(backButton);
        add(new JLabel()); add(resultLabel);

        setVisible(true);
    }
}
