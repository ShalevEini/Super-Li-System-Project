package Ui.Views.ShipmentManagerScreens;

import Ui.ViewModel.ShipmentManagerScreenViewModel.RemovdAndAddItemScreenViewModel;
import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.TransportModel;
import PresentationLayer.TransportMoulde.ItemModel;
import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import PresentationLayer.WorkerMoudle.BranchModel;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

public class AddRemoveItemScreenView {
    private final JFrame frame;
    private final RemovdAndAddItemScreenViewModel viewModel;
    private final JTextArea resultArea = new JTextArea();
    private final JPanel branchPanel = new JPanel();
    private List<BranchModel> currentBranches;
    private Date currentDate;
    private LocalDateTime currentDateTime;
    private ShiftBL.shiftType currentShiftType;
    private String currentDriver;
    private String currentTruck;
    private int mode;
    private String id;

    public AddRemoveItemScreenView(String id, int mode) {
        this.viewModel = new RemovdAndAddItemScreenViewModel();
        this.mode = mode;
        this.id = id;
        frame = new JFrame(mode == 1 ? "Add Item to Transport" : "Remove Item from Transport");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Transport Details"));

        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        JComboBox<ShiftBL.shiftType> shiftCombo = new JComboBox<>(ShiftBL.shiftType.values());

        JComboBox<String> driverCombo = new JComboBox<>();
        for (WorkerModel driver : viewModel.getAllDriver()) {
            driverCombo.addItem(driver.getId() + " - " + driver.getName());
        }

        JComboBox<String> truckCombo = new JComboBox<>();
        for (TruckModel truck : viewModel.getAllTrucks()) {
            truckCombo.addItem(truck.getLicensePlate());
        }

        inputPanel.add(new JLabel("Select Date:"));
        inputPanel.add(dateChooser);
        inputPanel.add(new JLabel("Shift Type:"));
        inputPanel.add(shiftCombo);
        inputPanel.add(new JLabel("Driver:"));
        inputPanel.add(driverCombo);
        inputPanel.add(new JLabel("Truck License Plate:"));
        inputPanel.add(truckCombo);

        JButton fetchButton = new JButton("Fetch Transport");
        fetchButton.addActionListener(e -> {
            try {
                currentDate = dateChooser.getDate();
                if (currentDate == null) throw new Exception("Date is required");
                currentDateTime = LocalDateTime.of(currentDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), LocalTime.MIDNIGHT);

                currentShiftType = (ShiftBL.shiftType) shiftCombo.getSelectedItem();
                currentDriver = ((String) driverCombo.getSelectedItem()).split(" - ")[0];
                currentTruck = (String) truckCombo.getSelectedItem();

                updateTransportDetails();
            } catch (Exception ex) {
                resultArea.setText("Error: " + ex.getMessage());
                branchPanel.removeAll();
                branchPanel.revalidate();
                branchPanel.repaint();
            }
        });

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(new JScrollPane(resultArea), BorderLayout.CENTER);
        centerPanel.setBorder(BorderFactory.createTitledBorder("Transport Info"));

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenShipmentManager(id);
        });

        JPanel southPanel = new JPanel();
        southPanel.add(backButton);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(fetchButton, BorderLayout.WEST);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(branchPanel, BorderLayout.EAST);
        frame.add(southPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void updateTransportDetails() {
        TransportModel transport = viewModel.getTransport(currentDateTime, currentShiftType, currentDriver, currentTruck);
        if (transport == null) {
            resultArea.setText("Transport not found.");
            branchPanel.removeAll();
            branchPanel.revalidate();
            branchPanel.repaint();
        } else {
            resultArea.setText(transport.toString());
            refreshBranches();
        }
    }

    private void refreshBranches() {
        branchPanel.removeAll();
        branchPanel.setLayout(new BoxLayout(branchPanel, BoxLayout.Y_AXIS));
        if (mode == 1) {
            currentBranches = viewModel.LegalBranches(currentDate, currentShiftType);
            branchPanel.setBorder(BorderFactory.createTitledBorder("Select Branch to Add Item"));
            for (BranchModel branch : currentBranches) {
                JButton branchButton = new JButton(branch.getBranchName());
                branchButton.addActionListener(ev -> openAddItemDialog(branch.getBranchName()));
                branchPanel.add(branchButton);
            }
        } else {
            currentBranches = viewModel.legalBranches(currentDateTime, currentShiftType, currentDriver, currentTruck);
            branchPanel.setBorder(BorderFactory.createTitledBorder("Select Branch to Remove Item"));
            for (BranchModel branch : currentBranches) {
                JButton branchButton = new JButton(branch.getBranchName());
                branchButton.addActionListener(ev -> openRemoveItemDialog(branch.getBranchName()));
                branchPanel.add(branchButton);
            }
        }
        branchPanel.revalidate();
        branchPanel.repaint();
    }

    private void openAddItemDialog(String branch) {
        List<ItemModel> items = viewModel.getAllItems();
        String[] itemNames = items.stream().map(ItemModel::getName).toArray(String[]::new);
        JComboBox<String> itemCombo = new JComboBox<>(itemNames);
        JTextField quantityField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 2));
        panel.add(new JLabel("Select Item:"));
        panel.add(itemCombo);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);

        int result = JOptionPane.showConfirmDialog(frame, panel, "Add Item", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int quantity = Integer.parseInt(quantityField.getText().trim());
                String product = (String) itemCombo.getSelectedItem();
                TransportModel transportModel = viewModel.addItemToTransport(quantity, product, currentDriver, branch, currentDateTime, currentTruck, currentShiftType);
                if (transportModel != null) {
                    JOptionPane.showMessageDialog(frame, "Item added successfully.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Item added fail.");
                }
                updateTransportDetails();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void openRemoveItemDialog(String branch) {
        List<ItemModel> items = viewModel.getAllTheLegalItems(currentDateTime, currentShiftType, currentDriver, currentTruck, branch);
        String[] itemNames = items.stream().map(ItemModel::getName).toArray(String[]::new);
        JComboBox<String> itemCombo = new JComboBox<>(itemNames);
        JTextField quantityField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 2));
        panel.add(new JLabel("Select Item to Remove:"));
        panel.add(itemCombo);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);

        int result = JOptionPane.showConfirmDialog(frame, panel, "Remove Item", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int quantity = Integer.parseInt(quantityField.getText().trim());
                String product = (String) itemCombo.getSelectedItem();
                TransportModel transportModel = viewModel.removeItemFromTransport(quantity, product, currentDriver, branch, currentDateTime, currentTruck, currentShiftType);
                if (transportModel != null) {
                    JOptionPane.showMessageDialog(frame, "Item removed successfully.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Item removed fail.");
                }
                updateTransportDetails();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}