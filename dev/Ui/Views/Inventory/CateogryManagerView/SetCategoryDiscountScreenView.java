package Ui.Views.Inventory.CateogryManagerView;

import Ui.ViewModel.CategoryManager.CategoryManagerViewModel;
import Ui.Views.Inventory.InventoryMenu;
import PresentationLayer.Inventory.CategoryPL;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SetCategoryDiscountScreenView extends JFrame {
    private final CategoryManagerViewModel viewModel;

    public SetCategoryDiscountScreenView() {
        this.viewModel = new CategoryManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Set Category Discount");
        setSize(400, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // כותרת
        JLabel titleLabel = new JLabel("Select Category and Enter Discount (%)", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel, BorderLayout.NORTH);

        // מרכז: קטגוריה + שדה הנחה
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JLabel categoryLabel = new JLabel("Category:");
        JComboBox<String> categoryComboBox = new JComboBox<>();

        List<CategoryPL> categories = viewModel.getAllCateogory();
        for (CategoryPL category : categories) {
            categoryComboBox.addItem(category.getName());
        }

        JLabel discountLabel = new JLabel("Discount (%):");
        JTextField discountField = new JTextField();

        centerPanel.add(categoryLabel);
        centerPanel.add(categoryComboBox);
        centerPanel.add(discountLabel);
        centerPanel.add(discountField);

        add(centerPanel, BorderLayout.CENTER);

        // כפתורים
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton setButton = new JButton("Set Discount");
        JButton backButton = new JButton("Back");

        setButton.addActionListener(e -> {
            String selectedCategory = (String) categoryComboBox.getSelectedItem();
            String discountText = discountField.getText().trim();

            if (discountText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a discount value.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                float discount = Float.parseFloat(discountText);
                if (discount < 0 || discount > 100) {
                    JOptionPane.showMessageDialog(this, "Discount must be between 0 and 100.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean success = viewModel.setCategoryDiscount(selectedCategory, discount);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Discount set successfully.");
                    this.dispose();
                    new InventoryMenu();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to set discount.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid discount value.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> {
            this.dispose();
            new InventoryMenu();
        });

        buttonPanel.add(setButton);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }
}
