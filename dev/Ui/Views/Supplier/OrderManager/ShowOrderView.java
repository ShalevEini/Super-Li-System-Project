package Ui.Views.Supplier.OrderManager;

import Ui.ViewModel.OrderManager.OrderViewModel;
import PresentationLayer.Suppliers.OrderPL;
import Ui.Views.Supplier.SupplierMenuView;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class ShowOrderView extends JFrame {
    private final OrderViewModel viewModel;

    public ShowOrderView() {
        this.viewModel = new OrderViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("View Order");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new FlowLayout());

        JLabel orderIdLabel = new JLabel("Order ID:");
        JTextField orderIdField = new JTextField(10);

        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField(10);

        JLabel dateLabel = new JLabel("Order Date:");
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");
        dateChooser.setPreferredSize(new Dimension(120, 25));

        JButton viewButton = new JButton("View");
        JButton backButton = new JButton("Back");

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);

        inputPanel.add(orderIdLabel);
        inputPanel.add(orderIdField);

        inputPanel.add(supplierIdLabel);
        inputPanel.add(supplierIdField);

        inputPanel.add(dateLabel);
        inputPanel.add(dateChooser);

        inputPanel.add(viewButton);
        inputPanel.add(backButton);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // View action
        viewButton.addActionListener(e -> {
            try {
                int orderId = Integer.parseInt(orderIdField.getText());
                int supplierId = Integer.parseInt(supplierIdField.getText());
                Date selectedDate = dateChooser.getDate();

                if (selectedDate == null) {
                    JOptionPane.showMessageDialog(this, "Please select a date.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                LocalDate orderDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

                // שימוש בפונקציה שלך:
                OrderPL order = viewModel.getOrder(orderId, supplierId, orderDate);

                if (order != null) {
                    resultArea.setText(order.toString());
                } else {
                    JOptionPane.showMessageDialog(this, "Order not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    resultArea.setText("");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric values.", "Input Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Back action
        backButton.addActionListener(e -> {
            dispose();
            new SupplierMenuView();
        });

        setVisible(true);
    }
}
