package Ui.Views.Inventory.CateogryManagerView;

import Ui.ViewModel.CategoryManager.CategoryManagerViewModel;
import Ui.Views.Inventory.InventoryMenu;

import javax.swing.*;
import java.awt.*;

public class AddCategoryScreenView extends JFrame {
    private final CategoryManagerViewModel viewModel;

    public AddCategoryScreenView() {
        this.viewModel = new CategoryManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Category");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // קלט
        JPanel inputPanel = new JPanel(new FlowLayout());
        JLabel nameLabel = new JLabel("Category Name:");
        JTextField nameField = new JTextField(20);
        inputPanel.add(nameLabel);
        inputPanel.add(nameField);

        // כפתורים
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Category");
        JButton backButton = new JButton("Back");

        addButton.addActionListener(e -> {
            String categoryName = nameField.getText().trim();
            if (categoryName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a category name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = viewModel.AddCategory(categoryName);
            if (success) {
                JOptionPane.showMessageDialog(this, "Category added successfully!");
                this.dispose(); // סוגר את החלון הנוכחי
                new InventoryMenu(); // פותח את תפריט המלאי
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add category. It may already exist.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> {
            this.dispose(); // סוגר את החלון
            new InventoryMenu(); // חוזר לתפריט
        });

        buttonPanel.add(addButton);
        buttonPanel.add(backButton);

        add(inputPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
