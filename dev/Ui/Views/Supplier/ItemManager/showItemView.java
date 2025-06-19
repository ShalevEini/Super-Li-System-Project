package Ui.Views.Supplier.ItemManager;

import PresentationLayer.Suppliers.ItemPL;
import Ui.ViewModel.ItemManager.ItemManagerViewModel;
import Ui.Views.Supplier.SupplierMenuView;

import javax.swing.*;
import java.awt.*;

public class showItemView extends JFrame {
    private final ItemManagerViewModel viewModel;

    public showItemView() {
        this.viewModel = new ItemManagerViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("View Item");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new FlowLayout());

        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField(5);

        JLabel catalogLabel = new JLabel("Catalog Number:");
        JTextField catalogField = new JTextField(5);

        JButton viewButton = new JButton("View");
        JButton backButton = new JButton("Back");

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);

        inputPanel.add(supplierIdLabel);
        inputPanel.add(supplierIdField);
        inputPanel.add(catalogLabel);
        inputPanel.add(catalogField);
        inputPanel.add(viewButton);
        inputPanel.add(backButton);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // View button action
        viewButton.addActionListener(e -> {
            try {
                int supplierId = Integer.parseInt(supplierIdField.getText());
                int catalogNumber = Integer.parseInt(catalogField.getText());

                ItemPL item = viewModel.GetItem(supplierId, catalogNumber);
                if (item != null) {
                    resultArea.setText(item.toString());
                } else {
                    JOptionPane.showMessageDialog(this, "Item not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    resultArea.setText("");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric values.", "Input Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Back button action
        backButton.addActionListener(e -> {
            dispose();
            new SupplierMenuView();
        });
        setVisible(true);
    }
}
