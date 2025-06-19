package Ui.Views.Inventory.CateogryManagerView;

import Ui.ViewModel.CategoryManager.CategoryManagerViewModel;
import Ui.Views.Inventory.InventoryMenu;
import PresentationLayer.Inventory.CategoryPL;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ViewCategory extends JFrame {
    private final CategoryManagerViewModel viewModel;

    public ViewCategory() {
        this.viewModel = new CategoryManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("View Category");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // כותרת
        JLabel titleLabel = new JLabel("Select Category to View Details", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel, BorderLayout.NORTH);

        // אזור בחירת קטגוריה
        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel categoryLabel = new JLabel("Category:");
        JComboBox<String> categoryComboBox = new JComboBox<>();
        selectionPanel.add(categoryLabel);
        selectionPanel.add(categoryComboBox);

        // טקסט פרטים
        JTextArea detailsArea = new JTextArea(10, 40);
        detailsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(detailsArea);

        // פאנל מרכזי
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(selectionPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // מילוי ComboBox
        List<CategoryPL> categories = viewModel.getAllCateogory();
        for (CategoryPL cat : categories) {
            categoryComboBox.addItem(cat.getName());
        }

        // פעולה כשנבחרת קטגוריה
        categoryComboBox.addActionListener(e -> {
            String selected = (String) categoryComboBox.getSelectedItem();
            if (selected != null) {
                CategoryPL cat = viewModel.ViewCategory(selected);
                StringBuilder info = new StringBuilder();
                info.append("Category: ").append(cat.getName()).append("\n");
                info.append("Discount: ").append(cat.getDiscount()).append("%\n\n");

                info.append("Items:\n");
                if (cat.getItems().isEmpty()) {
                    info.append("- None\n");
                } else {
                    for (String item : cat.getItems()) {
                        info.append("- ").append(item).append("\n");
                    }
                }

                info.append("\nSubcategories:\n");
                if (cat.getSubcategories().isEmpty()) {
                    info.append("- None\n");
                } else {
                    for (String sub : cat.getSubcategories()) {
                        info.append("- ").append(sub).append("\n");
                    }
                }

                detailsArea.setText(info.toString());
            }
        });

        // כפתור חזרה
        JPanel bottomPanel = new JPanel(new FlowLayout());
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            this.dispose();
            new InventoryMenu();
        });

        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
