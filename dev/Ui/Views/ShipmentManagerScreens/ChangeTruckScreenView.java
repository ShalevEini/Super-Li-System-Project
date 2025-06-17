package Ui.Views.ShipmentManagerScreens;

import Ui.ViewModel.ShipmentManagerScreenViewModel.ChangeDriverAndTruckScreenViewModel;
import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.TransportModel;
import PresentationLayer.TransportMoulde.TruckModel;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

public class ChangeTruckScreenView {
    private final JFrame frame;
    private final ChangeDriverAndTruckScreenViewModel viewModel;
    private final JTextArea resultArea = new JTextArea();
    private final JPanel truckPanel = new JPanel();
    private Date currentDate;
    private LocalDateTime currentDateTime;
    private ShiftBL.shiftType currentShiftType;
    private String currentDriver;
    private String currentTruck;
    private String id;
    private final JComboBox<String> truckCombo = new JComboBox<>();
    private final JComboBox<String> driverCombo = new JComboBox<>();

    public ChangeTruckScreenView(String id) {
        this.id = id;
        this.viewModel = new ChangeDriverAndTruckScreenViewModel();
        frame = new JFrame("Change Truck for Transport");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Transport Details"));

        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        JComboBox<ShiftBL.shiftType> shiftCombo = new JComboBox<>(ShiftBL.shiftType.values());

        for (var driver : viewModel.getAllDriver()) {
            driverCombo.addItem(driver.getId() + " - " + driver.getName());
        }

        for (var truck : viewModel.getAllTrucks()) {
            truckCombo.addItem(truck.getLicensePlate());
        }

        inputPanel.add(new JLabel("Date:"));
        inputPanel.add(dateChooser);
        inputPanel.add(new JLabel("Shift Type:"));
        inputPanel.add(shiftCombo);
        inputPanel.add(new JLabel("Driver:"));
        inputPanel.add(driverCombo);
        inputPanel.add(new JLabel("Current Truck License Plate:"));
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
                truckPanel.removeAll();
                truckPanel.revalidate();
                truckPanel.repaint();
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
        frame.add(truckPanel, BorderLayout.EAST);
        frame.add(southPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void updateTransportDetails() {
        TransportModel transport = viewModel.getTransport(currentDateTime, currentShiftType, currentDriver, currentTruck);
        if (transport == null) {
            resultArea.setText("Transport not found.");
            truckPanel.removeAll();
        } else {
            resultArea.setText(transport.toString());
            showTrucks();
        }
        truckPanel.revalidate();
        truckPanel.repaint();
    }

    private void showTrucks() {
        truckPanel.removeAll();
        truckPanel.setLayout(new BoxLayout(truckPanel, BoxLayout.Y_AXIS));
        truckPanel.setBorder(BorderFactory.createTitledBorder("Select Truck"));

        List<TruckModel> legalTrucks = viewModel.getLegalTrucks(currentDateTime, currentShiftType, currentTruck, currentDriver);
        if (legalTrucks == null || legalTrucks.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No legal trucks available.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (TruckModel truck : legalTrucks) {
            JButton button = new JButton(truck.getLicensePlate());
            button.addActionListener(ev -> {
                TransportModel result = viewModel.changeTruck(currentDriver, currentDateTime, currentTruck, currentShiftType, truck.getLicensePlate());
                if (result != null) {
                    truckCombo.setSelectedItem(truck.getLicensePlate());
                    JOptionPane.showMessageDialog(frame, "Truck changed successfully.");
                    currentTruck = truck.getLicensePlate();
                    updateTransportDetails();
                } else {
                    JOptionPane.showMessageDialog(frame, "Truck change failed.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
            truckPanel.add(button);
        }
    }
}