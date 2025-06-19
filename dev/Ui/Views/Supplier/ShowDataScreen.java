package Ui.Views.Supplier;

import PresentationLayer.Suppliers.ItemPL;
import PresentationLayer.Suppliers.OrderPL;
import PresentationLayer.Suppliers.SupplierPL;
import ServiceLayer.Suppliers.ItemSL;
import ServiceLayer.Suppliers.OrderSL;
import ServiceLayer.Suppliers.SupplierSL;
import Ui.ViewModel.supplierShowDATA;
import BuisnessLayer.Suppliers.ItemBL;
import BuisnessLayer.Suppliers.OrderBL;
import BuisnessLayer.Suppliers.SupplierBL;
import Ui.Views.StoreManager.StoreManagerScreenMenu;
import Ui.Views.Supplier.SupplierMenuView;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ShowDataScreen extends JFrame {
    private final supplierShowDATA viewModel;
    private int back;
    public ShowDataScreen(String input,int back) {
        this.viewModel = new supplierShowDATA();
        this.back=back;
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
            if(back==0){
                new SupplierMenuView();

            }else {
                new StoreManagerScreenMenu("1");
            }
        });
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // תוכן התצוגה
        StringBuilder sb = new StringBuilder();
        try {
            switch (input.toLowerCase()) {
                case "supplier":
                    sb.append("=== Suppliers ===\n");
                    for (Map.Entry<Integer, SupplierBL> entry : viewModel.getAllTheSupplier().entrySet()) {
                        SupplierSL supplierSL=new SupplierSL(entry.getValue());
                        SupplierPL supplierPL=new SupplierPL(supplierSL);
                        sb.append(supplierPL.toString()).append("\n\n");
                    }
                    break;

                case "item":
                    sb.append("=== Items ===\n");
                    for (Map.Entry<Integer, List<ItemBL>> entry : viewModel.getAllTheItem().entrySet()) {
                        sb.append("Supplier ID: ").append(entry.getKey()).append("\n");
                        for (ItemBL item : entry.getValue()) {
                            ItemSL itemSL=new ItemSL(item);
                            ItemPL itemPL=new ItemPL(itemSL);
                            sb.append("  - ").append(itemPL.toString()).append("\n");
                        }
                        sb.append("\n");
                    }
                    break;

                case "order":
                    sb.append("=== Orders ===\n");
                    for (OrderBL order : viewModel.getAllOrders()) {
                        OrderSL orderSL=new OrderSL(order);
                        OrderPL orderPL=new OrderPL(orderSL);
                        sb.append(orderPL.toString()).append("\n\n");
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
