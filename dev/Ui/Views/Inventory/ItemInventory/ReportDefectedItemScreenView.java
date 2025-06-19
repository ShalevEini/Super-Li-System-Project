package Ui.Views.Inventory.ItemInventory;

import Ui.ViewModel.ItemManagerInventory.ItemsManagerViewModel;
import PresentationLayer.Inventory.ItemPL;
import BuisnessLayer.Inventory.DefectItem;
import Ui.Views.Inventory.InventoryMenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Map;

public class ReportDefectedItemScreenView extends JFrame {
    private final ItemsManagerViewModel viewModel;

    public ReportDefectedItemScreenView() {
        this.viewModel = new ItemsManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Report Defected Item");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Load items
        Map<String, ItemPL> items = viewModel.getAllItems();
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No items available.");
            dispose();
            return;
        }

        // Item selection
        add(new JLabel("Select Item:"));
        JComboBox<String> itemComboBox = new JComboBox<>(items.keySet().toArray(new String[0]));
        add(itemComboBox);

        // Amount
        add(new JLabel("Defect Amount:"));
        JTextField amountField = new JTextField();
        add(amountField);

        // Defect type
        add(new JLabel("Defect Type:"));
        JComboBox<DefectItem.DefectType> typeComboBox = new JComboBox<>(DefectItem.DefectType.values());
        add(typeComboBox);

        // Report button
        JButton reportButton = new JButton("Report Defect");
        reportButton.addActionListener((ActionEvent e) -> {
            try {
                String itemName = (String) itemComboBox.getSelectedItem();
                int amount = Integer.parseInt(amountField.getText());
                DefectItem.DefectType type = (DefectItem.DefectType) typeComboBox.getSelectedItem();

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Amount must be positive.");
                    return;
                }

                boolean success = viewModel.reportDefectItem(itemName, amount, type);
                if (success){
                    JOptionPane.showMessageDialog(this, "Defect reported successfully.");

                    dispose();
                    new InventoryMenu();

                }
                else
                    JOptionPane.showMessageDialog(this, "Failed to report defect.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
        add(reportButton);

        // Back button
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {

            dispose();
            new InventoryMenu();
        });
        add(backButton);

        setVisible(true);
    }
}
