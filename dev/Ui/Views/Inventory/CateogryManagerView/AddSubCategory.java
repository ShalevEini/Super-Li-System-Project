package Ui.Views.Inventory.CateogryManagerView;

import Ui.ViewModel.CategoryManager.CategoryManagerViewModel;
import Ui.Views.Inventory.InventoryMenu;
import PresentationLayer.Inventory.CategoryPL;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AddSubCategory extends JFrame {
    private final CategoryManagerViewModel viewModel;

    public AddSubCategory() {
        this.viewModel = new CategoryManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Subcategory");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // טקסט כותרת
        JLabel titleLabel = new JLabel("Select Category and Enter Subcategory Name", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel, BorderLayout.NORTH);

        // קלט מרכזי
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JLabel categoryLabel = new JLabel("Parent Category:");
        JComboBox<String> categoryComboBox = new JComboBox<>();

        List<CategoryPL> categories = viewModel.getAllCateogory();
        for (CategoryPL category : categories) {
            categoryComboBox.addItem(category.getName());
        }

        JLabel subcategoryLabel = new JLabel("Subcategory Name:");
        JTextField subcategoryField = new JTextField();

        centerPanel.add(categoryLabel);
        centerPanel.add(categoryComboBox);
        centerPanel.add(subcategoryLabel);
        centerPanel.add(subcategoryField);

        add(centerPanel, BorderLayout.CENTER);

        // כפתורים
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Subcategory");
        JButton backButton = new JButton("Back");

        addButton.addActionListener(e -> {
            String parentCategory = (String) categoryComboBox.getSelectedItem();
            String subcategoryName = subcategoryField.getText().trim();

            if (subcategoryName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a subcategory name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = viewModel.AddSubCategory(parentCategory, subcategoryName);
            if (success) {
                JOptionPane.showMessageDialog(this, "Subcategory added successfully.");
                this.dispose();
                new InventoryMenu();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add subcategory.", "Error", JOptionPane.ERROR_MESSAGE);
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
