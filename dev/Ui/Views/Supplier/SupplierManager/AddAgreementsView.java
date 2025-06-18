package Ui.Views.Supplier.SupplierManager;

import Ui.ViewModel.Supplier.SupplierViewModel;
import Ui.Views.Supplier.SupplierMenuView;
import Utils.Suppliers.Day;
import Utils.Suppliers.PaymentTerm;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AddAgreementsView extends JFrame {
    private final SupplierViewModel viewModel;

    public AddAgreementsView() {
        this.viewModel = new SupplierViewModel();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Agreement");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        JPanel daysPanel = new JPanel(new GridLayout(4, 2)); // checkboxes for days

        JLabel agreementIdLabel = new JLabel("Agreement ID:");
        JTextField agreementIdField = new JTextField();

        JLabel supplierIdLabel = new JLabel("Supplier ID:");
        JTextField supplierIdField = new JTextField();

        JLabel paymentLabel = new JLabel("Payment Term:");
        JComboBox<PaymentTerm> paymentComboBox = new JComboBox<>(PaymentTerm.values());

        JLabel daysLabel = new JLabel("Delivery Days:");

        // Create a checkbox for each day
        JCheckBox[] dayCheckboxes = new JCheckBox[Day.values().length];
        int i = 0;
        for (Day day : Day.values()) {
            dayCheckboxes[i] = new JCheckBox(day.name());
            daysPanel.add(dayCheckboxes[i]);
            i++;
        }

        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");

        // Add components to form
        formPanel.add(agreementIdLabel); formPanel.add(agreementIdField);
        formPanel.add(supplierIdLabel); formPanel.add(supplierIdField);
        formPanel.add(paymentLabel); formPanel.add(paymentComboBox);
        formPanel.add(daysLabel); formPanel.add(new JLabel()); // spacer
        formPanel.add(daysPanel); // checkbox panel (inside form layout)

        JPanel buttonsPanel = new JPanel(new FlowLayout());
        buttonsPanel.add(submitButton);
        buttonsPanel.add(backButton);

        add(formPanel, BorderLayout.CENTER);
        add(buttonsPanel, BorderLayout.SOUTH);

        // Submit action
        submitButton.addActionListener(e -> {
            try {
                int agreementId = Integer.parseInt(agreementIdField.getText());
                int supplierId = Integer.parseInt(supplierIdField.getText());
                PaymentTerm paymentTerm = (PaymentTerm) paymentComboBox.getSelectedItem();

                List<Day> selectedDays = new ArrayList<>();
                for (int j = 0; j < dayCheckboxes.length; j++) {
                    if (dayCheckboxes[j].isSelected()) {
                        selectedDays.add(Day.values()[j]);
                    }
                }

                if (viewModel.AddAgreement(agreementId, supplierId, paymentTerm, selectedDays)) {
                    JOptionPane.showMessageDialog(this, "Agreement added successfully.");
                    dispose();
                    new SupplierMenuView();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add agreement.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric IDs.", "Input Error", JOptionPane.WARNING_MESSAGE);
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
