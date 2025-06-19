package Ui.Views.Inventory.ItemInventory;

import Ui.ViewModel.ItemManagerInventory.ItemsManagerViewModel;
import PresentationLayer.Inventory.ItemPL;
import Ui.Views.Inventory.InventoryMenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Map;

public class AddStockToItemScreenView extends JFrame {
    private final ItemsManagerViewModel viewModel;
    private String kind;
    public AddStockToItemScreenView(String kind) {
        this.viewModel = new ItemsManagerViewModel();
        this.kind=kind;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Stock to Item");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        // שליפת כל הפריטים
        Map<String, ItemPL> items = viewModel.getAllItems();
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No items available.");
            dispose();
            return;
        }

        // ComboBox לפריטים
        add(new JLabel("Select Item:"));
        JComboBox<String> itemComboBox = new JComboBox<>(items.keySet().toArray(new String[0]));
        add(itemComboBox);

        // שדה לכמות
        add(new JLabel("Amount to Add:"));
        JTextField amountField = new JTextField();
        add(amountField);

        // כפתור אישור
        JButton submitButton = new JButton("Add Stock");
        submitButton.addActionListener((ActionEvent e) -> {
            try {
                String selectedItem = (String) itemComboBox.getSelectedItem();
                int amount = Integer.parseInt(amountField.getText());

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Amount must be positive.");
                    return;
                }

                boolean success =false;
                if(kind.equals("addStock")){
                     success = viewModel.addStock(selectedItem, amount);

                } else if (kind.equals("moveToShelf")) {
                    success = viewModel.moveToShelf(selectedItem, amount);

                } else if (kind.equals("removeFromShelf")) {
                    success = viewModel.removeFromShelf(selectedItem, amount);

                }


                if (success){
                    JOptionPane.showMessageDialog(this, "Stock updated successfully.");
                dispose();
                new InventoryMenu();
            }
                else
                    JOptionPane.showMessageDialog(this, "Failed to update stock.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount value.");
            }
        });
        add(submitButton);

        // כפתור חזור
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {

            dispose();
            new InventoryMenu();
        });
        add(backButton);

        setVisible(true);
    }
}
