package Ui.Views.Inventory.ItemInventory;

import Ui.ViewModel.ItemManagerInventory.ItemsManagerViewModel;
import PresentationLayer.Inventory.CategoryPL;
import Ui.Views.Inventory.InventoryMenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class AddItemScreen extends JFrame {
    private final ItemsManagerViewModel viewModel;
    private final List<JCheckBox> categoryCheckBoxes = new ArrayList<>();

    public AddItemScreen() {
        this.viewModel = new ItemsManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add New Item");
        setSize(500, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(0, 2, 10, 10));

        // Fields
        JTextField nameField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField manufacturerField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField minAmountField = new JTextField();

        add(new JLabel("Item Name:"));
        add(nameField);

        add(new JLabel("Location:"));
        add(locationField);

        add(new JLabel("Manufacturer:"));
        add(manufacturerField);

        add(new JLabel("Initial Price:"));
        add(priceField);

        add(new JLabel("Min Amount:"));
        add(minAmountField);

        // Category checkboxes
        add(new JLabel("Categories:"));
        add(new JLabel("")); // spacer

        for (CategoryPL category : viewModel.getAllCateogory()) {
            JCheckBox checkBox = new JCheckBox(category.getName());
            categoryCheckBoxes.add(checkBox);
            add(checkBox);
            add(new JLabel("")); // empty cell for alignment
        }

        // Submit button
        JButton submitButton = new JButton("Add Item");
        submitButton.addActionListener((ActionEvent e) -> {
            try {
                String name = nameField.getText();
                String location = locationField.getText();
                String manufacturer = manufacturerField.getText();
                float price = Float.parseFloat(priceField.getText());
                int minAmount = Integer.parseInt(minAmountField.getText());

                List<String> selectedCategories = new ArrayList<>();
                for (JCheckBox cb : categoryCheckBoxes) {
                    if (cb.isSelected()) {
                        selectedCategories.add(cb.getText());
                    }
                }

                boolean success = viewModel.addItem(
                        name, location, manufacturer, price,
                        selectedCategories.toArray(new String[0]),
                        minAmount
                );

                if (success) {
                    JOptionPane.showMessageDialog(this, "Item added successfully!");
                    dispose(); // סגור את המסך
                    new InventoryMenu();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add item.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // Back button
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            dispose(); // סגור את המסך
            new InventoryMenu();        });

        // Add buttons to screen
        add(submitButton);
        add(backButton);

        setVisible(true);
    }
}
