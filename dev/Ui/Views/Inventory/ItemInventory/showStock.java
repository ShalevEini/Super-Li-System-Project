package Ui.Views.Inventory.ItemInventory;

import Ui.ViewModel.ItemManagerInventory.ItemsManagerViewModel;
import PresentationLayer.Inventory.ItemPL;
import Ui.Views.Inventory.InventoryMenu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

public class showStock extends JFrame {
    private final ItemsManagerViewModel viewModel;

    public showStock() {
        this.viewModel = new ItemsManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Stock Level Report");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Column names
        String[] columnNames = {"Item", "Shelf", "Warehouse", "Total","MinAmount"};

        // Table model
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        // Fetch items
        Map<String, ItemPL> items = viewModel.getAllItems();
        for (ItemPL item : items.values()) {
            String name = item.getName();
            int shelf = item.getShelfCount();
            int warehouse = item.getWarehouseCount();
            int total = shelf + warehouse;



            Object[] row = {name, shelf, warehouse, total,item.getMinAmount()};
            model.addRow(row);
        }

        // Create table
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Back button
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            dispose();
            new InventoryMenu();
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
