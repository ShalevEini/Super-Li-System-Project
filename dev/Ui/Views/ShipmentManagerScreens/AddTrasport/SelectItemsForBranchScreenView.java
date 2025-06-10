// Updated SelectItemsForBranchScreenView.java
package Ui.Views.ShipmentManagerScreens.AddTrasport;

import PresentationLayer.TransportMoulde.ItemModel;
import Ui.ViewModel.ShipmentManagerScreenViewModel.CreateTranpsportViewModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

public class SelectItemsForBranchScreenView {
    private final JDialog dialog;
    private final Map<String, JTextField> itemQuantityFields = new HashMap<>();
    private final BiConsumer<String, Map<String, Integer>> onSubmitCallback;
    private final String branchName;

    public SelectItemsForBranchScreenView(String branchName, CreateTranpsportViewModel viewModel,
                                          BiConsumer<String, Map<String, Integer>> onSubmitCallback) {
        this.branchName = branchName;
        this.onSubmitCallback = onSubmitCallback;
        dialog = new JDialog((Frame) null, "Select Items for Branch: " + branchName, true);
        dialog.setSize(400, 500);
        dialog.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        List<ItemModel> items = viewModel.getAllItems();
        if (items != null) {
            for (ItemModel item : items) {
                JPanel itemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                JLabel label = new JLabel(item.getName() + " (" + item.getWeight() + " kg)");
                JTextField quantityField = new JTextField(5);
                itemPanel.add(label);
                itemPanel.add(quantityField);
                formPanel.add(itemPanel);
                itemQuantityFields.put(item.getName(), quantityField);
            }
        } else {
            JLabel errorLabel = new JLabel("Failed to load items.");
            formPanel.add(errorLabel);
        }

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(this::handleSubmit);

        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.add(submitButton, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }

    private void handleSubmit(ActionEvent e) {
        Map<String, Integer> selectedItems = new HashMap<>();
        for (Map.Entry<String, JTextField> entry : itemQuantityFields.entrySet()) {
            try {
                int quantity = Integer.parseInt(entry.getValue().getText());
                if (quantity > 0) {
                    selectedItems.put(entry.getKey(), quantity);
                }
            } catch (NumberFormatException ignored) {
            }
        }

        dialog.dispose();
        if (!selectedItems.isEmpty()) {
            onSubmitCallback.accept(branchName, selectedItems);
        }
    }
}