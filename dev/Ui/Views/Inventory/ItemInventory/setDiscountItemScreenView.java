package Ui.Views.Inventory.ItemInventory;

import Ui.ViewModel.ItemManagerInventory.ItemsManagerViewModel;
import PresentationLayer.Inventory.ItemPL;
import Ui.Views.Inventory.InventoryMenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Map;

public class setDiscountItemScreenView extends JFrame {
    private final ItemsManagerViewModel viewModel;

    public setDiscountItemScreenView() {
        this.viewModel = new ItemsManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Set Item Discount");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        // Fetch items
        Map<String, ItemPL> items = viewModel.getAllItems();
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No items available.");
            dispose();
            return;
        }

        // ComboBox of item names
        add(new JLabel("Select Item:"));
        JComboBox<String> itemComboBox = new JComboBox<>(items.keySet().toArray(new String[0]));
        add(itemComboBox);

        // Input field for discount
        add(new JLabel("Discount (%):"));
        JTextField discountField = new JTextField();
        add(discountField);

        // Submit button
        JButton submitButton = new JButton("Set Discount");
        submitButton.addActionListener((ActionEvent e) -> {
            try {
                String selectedItem = (String) itemComboBox.getSelectedItem();
                float discount = Float.parseFloat(discountField.getText());

                if (discount < 0 || discount > 100) {
                    JOptionPane.showMessageDialog(this, "Discount must be between 0 and 100.");
                    return;
                }

                boolean success = viewModel.setItemDiscount(selectedItem, discount);
                if (success){
                    JOptionPane.showMessageDialog(this, "Discount updated successfully.");
                    dispose();
                    new InventoryMenu();
                }
                else
                    JOptionPane.showMessageDialog(this, "Failed to update discount.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid discount value.");
            }
        });
        add(submitButton);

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
