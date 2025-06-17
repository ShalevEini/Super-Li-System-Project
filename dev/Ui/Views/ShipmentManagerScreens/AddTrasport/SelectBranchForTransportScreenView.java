package Ui.Views.ShipmentManagerScreens.AddTrasport;

import PresentationLayer.TransportMoulde.SiteModel;
import PresentationLayer.TransportMoulde.TruckModel;
import Ui.ViewModel.ShipmentManagerScreenViewModel.CreateTranpsportViewModel;
import PresentationLayer.WorkerMoudle.BranchModel;
import DomainLayer.Shift.ShiftBL;
import Ui.Views.ShipmentManagerScreens.MenuScreenShipmentManager;
import Ui.Views.ShipmentManagerScreens.SelectTruckScreenView;

import javax.swing.*;
import java.awt.*;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SelectBranchForTransportScreenView {
    private JFrame frame;
    private CreateTranpsportViewModel viewModel;
    private final Map<String, Map<String, Integer>> selectedBranchesItems = new HashMap<>();
    private JTextArea summaryTextArea;
    private String id;

    public SelectBranchForTransportScreenView(Date date, ShiftBL.shiftType shiftType, String id) {
        this.id = id;
        viewModel = new CreateTranpsportViewModel(date, shiftType);
        frame = new JFrame("Select Branch for Transport");
        frame.setSize(900, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel header = new JLabel("Select a Branch:", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(header, BorderLayout.NORTH);

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        List<BranchModel> branches = viewModel.LegalBranches();
        if (branches != null) {
            for (BranchModel branch : branches) {
                JButton branchButton = new JButton(branch.getBranchName());
                branchButton.setAlignmentX(Component.CENTER_ALIGNMENT);
                branchButton.setMaximumSize(new Dimension(400, 40));
                branchButton.addActionListener(e -> new SelectItemsForBranchScreenView(
                        branch.getBranchName(),
                        viewModel,
                        this::handleSelectedItemsForBranch
                ));
                listPanel.add(branchButton);
                listPanel.add(Box.createVerticalStrut(10));
            }
        } else {
            listPanel.add(new JLabel("No available branches."));
        }

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Available Branches"));
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel summaryPanel = new JPanel(new BorderLayout());
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Selected Items Summary"));

        summaryTextArea = new JTextArea(10, 30);
        summaryTextArea.setEditable(false);
        JScrollPane summaryScrollPane = new JScrollPane(summaryTextArea);
        summaryPanel.add(summaryScrollPane, BorderLayout.CENTER);

        frame.add(summaryPanel, BorderLayout.EAST);

        // Bottom panel with both buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        bottomPanel.setBackground(Color.decode("#f9f9f9"));

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        backButton.setFocusPainted(false);
        backButton.setBackground(new Color(230, 230, 230));
        backButton.setPreferredSize(new Dimension(120, 35));
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenShipmentManager(id);
        });

        JButton doneButton = new JButton("Done");
        doneButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        doneButton.setFocusPainted(false);
        doneButton.setBackground(new Color(180, 220, 180));
        doneButton.setPreferredSize(new Dimension(120, 35));
        doneButton.addActionListener(e -> {
            if (selectedBranchesItems.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Please select items for at least one branch before proceeding.",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                frame.dispose();
                List<TruckModel> truckModels = viewModel.getAvailableTruck(selectedBranchesItems);
                List<SiteModel> siteModels = viewModel.LegalSite();
                if (truckModels.isEmpty() || siteModels.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "There is no truck available that can handle this transport.",
                            "Information",
                            JOptionPane.INFORMATION_MESSAGE);
                    new MenuScreenShipmentManager(id);
                } else {
                    new SelectTruckScreenView(truckModels, siteModels, id, viewModel, selectedBranchesItems);
                }
            }
        });

        bottomPanel.add(backButton);
        bottomPanel.add(doneButton);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleSelectedItemsForBranch(String branchName, Map<String, Integer> selectedItems) {
        if (selectedItems != null && !selectedItems.isEmpty()) {
            selectedBranchesItems.put(branchName, selectedItems);
            JOptionPane.showMessageDialog(frame,
                    "Items added successfully for branch: " + branchName,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            updateSummaryText();
        }
    }

    private void updateSummaryText() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Map<String, Integer>> entry : selectedBranchesItems.entrySet()) {
            String branch = entry.getKey();
            sb.append("Branch: ").append(branch).append("\n");
            for (Map.Entry<String, Integer> itemEntry : entry.getValue().entrySet()) {
                sb.append("  - ").append(itemEntry.getKey())
                        .append(": ").append(itemEntry.getValue()).append("\n");
            }
            sb.append("\n");
        }
        summaryTextArea.setText(sb.toString());
    }
}
