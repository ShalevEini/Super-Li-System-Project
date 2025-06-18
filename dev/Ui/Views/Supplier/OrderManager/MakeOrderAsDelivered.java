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

public class MakeOrderAsDelivered extends JFrame {
    private final OrderViewModel viewModel;

    public MakeOrderAsDelivered() {
        this.viewModel = new OrderViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Mark Order as Delivered");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        JLabel orderIdLabel = new JLabel("Order ID:");
        JTextField orderIdField = new JTextField();

        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField();

        JLabel dateLabel = new JLabel("Delivery Date:");
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");

        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");

        add(supplierIdLabel); add(supplierIdField);
        add(orderIdLabel); add(orderIdField);
        add(dateLabel); add(dateChooser);
        add(submitButton); add(backButton);

        // Submit action
        submitButton.addActionListener(e -> {
            try {
                int orderId = Integer.parseInt(orderIdField.getText());
                Date selectedDate = dateChooser.getDate();

                if (selectedDate == null) {
                    JOptionPane.showMessageDialog(this, "Please select a delivery date.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                LocalDate deliveryDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                int supplierId = Integer.parseInt(supplierIdField.getText());

                OrderPL order = viewModel.markOrderAsDelivered(orderId, deliveryDate,supplierId);
                if (order != null) {
                    JOptionPane.showMessageDialog(this, "Order marked as delivered successfully!");
                    dispose();
                    new SupplierMenuView();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to mark order as delivered.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Order ID must be numeric.", "Input Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new SupplierMenuView();
        });
        setVisible(true);
    }
}
