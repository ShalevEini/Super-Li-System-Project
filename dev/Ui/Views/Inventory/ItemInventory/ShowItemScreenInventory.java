package Ui.Views.Inventory.ItemInventory;

import Ui.ViewModel.ItemManagerInventory.ItemsManagerViewModel;
import PresentationLayer.Inventory.ItemPL;
import Ui.Views.Inventory.InventoryMenu;

import javax.swing.*;
import java.awt.*;

public class ShowItemScreenInventory extends JFrame {
    private final ItemsManagerViewModel viewModel;
    private final JTextArea itemTextArea;
    private final JTextField itemNameField;

    public ShowItemScreenInventory() {
        this.viewModel = new ItemsManagerViewModel();
        setTitle("View Item");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top panel with input field and button
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.add(new JLabel("Enter Item Name:"));
        itemNameField = new JTextField(20);
        topPanel.add(itemNameField);
        JButton searchButton = new JButton("Search");
        topPanel.add(searchButton);
        add(topPanel, BorderLayout.NORTH);

        // Text area to display item details
        itemTextArea = new JTextArea();
        itemTextArea.setEditable(false);
        itemTextArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        itemTextArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(itemTextArea);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with back button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back");
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Action listeners
        searchButton.addActionListener(e -> {
            String itemName = itemNameField.getText().trim();
            if (!itemName.isEmpty()) {
                ItemPL item = viewModel.ViewItem(itemName);
                if (item != null) {
                    String b="";
                    if(viewModel.needsRestock(itemName)){
                         b=item.toString()+"\n"+"WARNING: Item needs restocking!";
                    }
                    else {
                         b=item.toString();
                    }

                    itemTextArea.setText(b);
                } else {
                    itemTextArea.setText("❌ Item not found: " + itemName);
                }
            } else {
                itemTextArea.setText("⚠️ Please enter an item name.");
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new InventoryMenu();
        });

        setVisible(true);
    }
}
