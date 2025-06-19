package Ui.Views.Inventory.CateogryManagerView;

import Ui.ViewModel.CategoryManager.CategoryManagerViewModel;
import Ui.Views.Inventory.InventoryMenu;
import PresentationLayer.Inventory.CategoryPL;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AddItemToCategoryScreenView extends JFrame {
    private final CategoryManagerViewModel viewModel;

    public AddItemToCategoryScreenView() {
        this.viewModel = new CategoryManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Item to Category");
        setSize(450, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // כותרת
        JLabel titleLabel = new JLabel("Select Category and Enter Item Name", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel, BorderLayout.NORTH);

        // פאנל מרכזי
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JLabel categoryLabel = new JLabel("Category:");
        JComboBox<String> categoryComboBox = new JComboBox<>();

        List<CategoryPL> categories = viewModel.getAllCateogory();
        for (CategoryPL cat : categories) {
            categoryComboBox.addItem(cat.getName());
        }

        JLabel itemLabel = new JLabel("Item Name:");
        JTextField itemField = new JTextField();

        centerPanel.add(categoryLabel);
        centerPanel.add(categoryComboBox);
        centerPanel.add(itemLabel);
        centerPanel.add(itemField);
        add(centerPanel, BorderLayout.CENTER);

        // כפתורים
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Item");
        JButton backButton = new JButton("Back");

        addButton.addActionListener(e -> {
            String categoryName = (String) categoryComboBox.getSelectedItem();
            String itemName = itemField.getText().trim();

            if (itemName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an item name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = viewModel.addItemToCategory(categoryName, itemName);
            if (success) {
                JOptionPane.showMessageDialog(this, "Item added to category successfully.");
                itemField.setText("");
                this.dispose();
                new InventoryMenu();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add item to category.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> {
            this.dispose();
            new InventoryMenu();
        });

        buttonPanel.add(addButton);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
