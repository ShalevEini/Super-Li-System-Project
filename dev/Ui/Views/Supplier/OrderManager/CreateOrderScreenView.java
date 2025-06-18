package Ui.Views.Supplier.OrderManager;

import Ui.ViewModel.OrderManager.OrderViewModel;
import PresentationLayer.Suppliers.OrderPL;
import Ui.Views.Supplier.SupplierMenuView;
import Utils.Suppliers.DeliveryMethod;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class CreateOrderScreenView extends JFrame {
    private final OrderViewModel viewModel;

    public CreateOrderScreenView() {
        this.viewModel = new OrderViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Create Order");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(9, 2, 10, 10));

        // Fields
        JLabel orderIdLabel = new JLabel("Order ID:");
        JTextField orderIdField = new JTextField();

        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField();

        JLabel orderDateLabel = new JLabel("Order Date:");
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");
        dateChooser.setDate(new Date()); // default to today

        JLabel deliveryMethodLabel = new JLabel("Delivery Method:");
        JComboBox<DeliveryMethod> deliveryMethodComboBox = new JComboBox<>(DeliveryMethod.values());

        JButton submitButton = new JButton("Create Order");
        JButton backButton = new JButton("Back");

        // Add components
        add(orderIdLabel); add(orderIdField);
        add(supplierIdLabel); add(supplierIdField);

        add(orderDateLabel); add(dateChooser);
        add(deliveryMethodLabel); add(deliveryMethodComboBox);
        add(submitButton); add(backButton);

        // Submit action
        submitButton.addActionListener(e -> {
            try {
                int orderId = Integer.parseInt(orderIdField.getText());
                int supplierId = Integer.parseInt(supplierIdField.getText());


                Date selectedDate = dateChooser.getDate();
                if (selectedDate == null) {
                    JOptionPane.showMessageDialog(this, "Please select an order date.", "Date Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                LocalDate orderDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

                DeliveryMethod deliveryMethod = (DeliveryMethod) deliveryMethodComboBox.getSelectedItem();

                OrderPL order = viewModel.createOrder(orderId, supplierId, orderDate, deliveryMethod);

                if (order != null) {
                    JOptionPane.showMessageDialog(this, "Order created successfully.");
                    dispose();
                    new SupplierMenuView();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to create order.", "Error", JOptionPane.ERROR_MESSAGE);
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
