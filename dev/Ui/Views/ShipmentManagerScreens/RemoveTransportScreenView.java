package Ui.Views.ShipmentManagerScreens;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Ui.ViewModel.ShipmentManagerScreenViewModel.RemoveTransportScreenViewModel;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

public class RemoveTransportScreenView {
    private final JFrame frame;
    private final RemoveTransportScreenViewModel viewModel;
    private final String id;

    public RemoveTransportScreenView(String id) {
        this.id = id;
        this.viewModel = new RemoveTransportScreenViewModel();
        this.frame = new JFrame("Remove Transport");
        frame.setSize(500, 350);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel header = new JLabel("Remove a Transport", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(header, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Date
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");

        // Shift type
        JComboBox<ShiftBL.shiftType> shiftCombo = new JComboBox<>(ShiftBL.shiftType.values());

        // Driver combo box
        JComboBox<WorkerModel> driverCombo = new JComboBox<>();
        List<WorkerModel> drivers = viewModel.getAllDriver();
        if (drivers != null) {
            for (WorkerModel driver : drivers) {
                driverCombo.addItem(driver);
            }
        }
        driverCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof WorkerModel w) {
                    setText(w.getId() + " - " + w.getName());
                }
                return this;
            }
        });

        // Truck combo box
        JComboBox<TruckModel> truckCombo = new JComboBox<>();
        List<TruckModel> trucks = viewModel.getAllTrucks();
        if (trucks != null) {
            for (TruckModel truck : trucks) {
                truckCombo.addItem(truck);
            }
        }
        truckCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof TruckModel t) {
                    setText(t.getLicensePlate());
                }
                return this;
            }
        });

        // Add to panel
        inputPanel.add(new JLabel("Date:"));
        inputPanel.add(dateChooser);
        inputPanel.add(new JLabel("Shift Type:"));
        inputPanel.add(shiftCombo);
        inputPanel.add(new JLabel("Driver:"));
        inputPanel.add(driverCombo);
        inputPanel.add(new JLabel("Truck:"));
        inputPanel.add(truckCombo);

        // Buttons
        JButton removeButton = new JButton("Remove");
        JButton backButton = new JButton("Back");

        removeButton.addActionListener(e -> {
            Date selectedDate = dateChooser.getDate();
            ShiftBL.shiftType shiftType = (ShiftBL.shiftType) shiftCombo.getSelectedItem();
            WorkerModel selectedDriver = (WorkerModel) driverCombo.getSelectedItem();
            TruckModel selectedTruck = (TruckModel) truckCombo.getSelectedItem();

            if (selectedDate == null || selectedDriver == null || selectedTruck == null) {
                JOptionPane.showMessageDialog(frame, "Please fill all fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            LocalDate date = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDateTime dateTime = date.atStartOfDay();

            var result = viewModel.removeTransport(dateTime, shiftType, selectedDriver.getId(), selectedTruck.getLicensePlate());
            if (result != null) {
                JOptionPane.showMessageDialog(frame, "Transport removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                frame.dispose();
                new MenuScreenShipmentManager(id);
            } else {
                JOptionPane.showMessageDialog(frame, "Failed to remove transport. Please check the inputs.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenShipmentManager(id);
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(removeButton);

        frame.add(inputPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
