package Ui.Views.Supplier.SupplierManager;

import Ui.ViewModel.Supplier.SupplierViewModel;
import Ui.Views.Supplier.SupplierMenuView;
import PresentationLayer.Suppliers.SupplierPL;

import javax.swing.*;
import java.awt.*;

public class ViewSupplierView extends JFrame {
    private final SupplierViewModel viewModel;
    private int kind;
    public ViewSupplierView(int kind) {
        this.viewModel = new SupplierViewModel();
        this.kind=kind;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("View Supplier");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new FlowLayout());
        JLabel idLabel = new JLabel("Supplier ID:");
        JTextField idField = new JTextField(10);
        JButton viewButton = new JButton("View");
        JButton backButton = new JButton("Back");

        inputPanel.add(idLabel);
        inputPanel.add(idField);
        inputPanel.add(viewButton);
        inputPanel.add(backButton);

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // View button action
        viewButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                SupplierPL supplier = viewModel.ViewSupplier(id);
                if (supplier != null) {
                    if (kind==1){
                        resultArea.setText(supplier.toString());

                    } else if (kind==0) {
                        resultArea.setText(supplier.SupplierDetails());

                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Supplier not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    resultArea.setText("");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID.", "Input Error", JOptionPane.WARNING_MESSAGE);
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
