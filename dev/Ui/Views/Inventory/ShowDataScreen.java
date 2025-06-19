package Ui.Views.Inventory;

import PresentationLayer.Inventory.InventoryMenu;
import Ui.ViewModel.InventoryShowDATA;
import PresentationLayer.Inventory.CategoryPL;
import PresentationLayer.Inventory.ItemPL;
import BuisnessLayer.Inventory.DefectItem;
import Ui.Views.StoreManager.StoreManagerScreenMenu;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ShowDataScreen extends JFrame {
    private final InventoryShowDATA viewModel;
    private int back;

    public ShowDataScreen(String input, int back) {
        this.viewModel = new InventoryShowDATA();
        this.back = back;
        initializeUI(input);
    }

    private void initializeUI(String input) {
        setTitle("Show Data - " + input);
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            dispose();
            if (back == 0) {
                new StoreManagerScreenMenu("1");
            }
            else if (back == 1) {
                new InventoryMenu();
            }
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // הצגת הנתונים
        StringBuilder sb = new StringBuilder();
        try {
            switch (input.toLowerCase()) {
                case "items":
                    sb.append("=== Items ===\n");
                    for (Map.Entry<String, ItemPL> entry : viewModel.getAllItems().entrySet()) {
                        sb.append(entry.getValue().toString()).append("\n\n");
                    }
                    break;

                case "categories":
                    sb.append("=== Categories ===\n");
                    for (CategoryPL category : viewModel.getAllCateogory()) {
                        sb.append(category.toString()).append("\n");
                    }
                    break;

                case "defects":
                    sb.append("=== Defective Items ===\n");
                    for (DefectItem defect : viewModel.getAllTheDefectedItems()) {
                        sb.append(defect.toString()).append("\n\n");
                    }
                    break;

                default:
                    sb.append("Invalid input: ").append(input);
            }
        } catch (Exception ex) {
            sb.append("Error loading data: ").append(ex.getMessage());
        }

        outputArea.setText(sb.toString());

        setVisible(true);
    }
}
