package Ui.Views.ShipmentManagerScreens;

import PresentationLayer.TransportMoulde.ItemModel;
import PresentationLayer.TransportMoulde.TransportDocumentModel;
import Ui.ViewModel.ShipmentManagerScreenViewModel.ShowTransportScreenViewModel;
import PresentationLayer.TransportMoulde.TransportModel;
import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import DomainLayer.Shift.ShiftBL;

import javax.swing.*;
import Ui.Views.StoreManager.StoreManagerScreenMenu;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class ShowTransportScreenView {
    private final JFrame frame;
    private final ShowTransportScreenViewModel viewModel;
    private final JPanel resultPanel = new JPanel();
    private int userType;
    private String userId;

    public ShowTransportScreenView(String id, int choice, int type) {
        this.viewModel = new ShowTransportScreenViewModel();
        this.userId = id;
        this.userType = type;

        // הכנת המסך מראש אבל לא מציגים אותו עדיין
        frame = new JFrame("Show Transports");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Transport Information", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(resultPanel);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        backButton.setFocusPainted(false);
        backButton.addActionListener(e -> goBack());
        buttonPanel.add(backButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        switch (choice) {
            case 1 -> {
                displayTransports(viewModel.getAllTheComplitedTransports(), "Completed Transports");
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
            case 2 -> {
                displayTransports(viewModel.getAllTheFutureTransports(), "Future Transports");
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
            case 3 -> openFindSpecificDialog();
            default -> {
                showError("Invalid choice. Use 1 for Completed, 2 for Future, 3 for Specific.");
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
        }
    }


    private void goBack() {
        frame.dispose();
        if (userType == 1) {
            new MenuScreenShipmentManager(userId);
        } else {
            new StoreManagerScreenMenu("1");
        }
    }

    private void displayTransports(List<TransportModel> transports, String title) {
        resultPanel.removeAll();

        JLabel header = new JLabel(title);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        resultPanel.add(header);
        resultPanel.add(Box.createVerticalStrut(10));

        if (transports == null || transports.isEmpty()) {
            resultPanel.add(createLabel("No transports found."));
        } else {
            for (TransportModel transport : transports) {
                JPanel transportCard = createTransportCard(transport);
                resultPanel.add(transportCard);
                resultPanel.add(Box.createVerticalStrut(15));
            }
        }

        resultPanel.revalidate();
        resultPanel.repaint();
    }

    private JPanel createTransportCard(TransportModel transport) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        card.setBackground(new Color(240, 248, 255));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(createLabel("📅 Date & Time: " + transport.getDateTime()));
        card.add(createLabel("🌙 Shift Type: " + (transport.getShiftType() != null ? transport.getShiftType().name() : "N/A")));
        card.add(createLabel("👤 Driver ID: " + transport.getDriver()));
        card.add(createLabel("🚚 Truck License: " + transport.getTruckLicensePlate()));
        card.add(createLabel("🏭 Source Site: " + transport.getSource().getAddress()));
        card.add(createLabel("⚖️ Total Shipment Weight: " + transport.getShipmentWeight() + " kg"));

        card.add(Box.createVerticalStrut(8));
        JLabel destinationsLabel = new JLabel("📦 Destinations:");
        destinationsLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        destinationsLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        card.add(destinationsLabel);

        for (TransportDocumentModel doc : transport.getDestinations()) {
            card.add(createDestinationCard(doc));
        }

        return card;
    }

    private JPanel createDestinationCard(TransportDocumentModel doc) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(255, 255, 240));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(createLabel("🏪 Destination Branch: " + doc.getDestination().getBranchName()));
        panel.add(createLabel("🛒 Items:"));

        for (Map.Entry<ItemModel, Integer> entry : doc.getItems().entrySet()) {
            ItemModel item = entry.getKey();
            int quantity = entry.getValue();
            String line = String.format("   • %s | %.2f kg × %d = %.2f kg",
                    item.getName(), item.getWeight(), quantity, item.getWeight() * quantity);
            panel.add(createLabel(line));
        }

        panel.add(Box.createVerticalStrut(4));
        panel.add(createLabel("⚖️ Total Destination Weight: " + doc.getItemTotalWeight() + " kg"));

        return panel;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
        return label;
    }

    private void showError(String message) {
        resultPanel.removeAll();
        JLabel error = new JLabel(message);
        error.setFont(new Font("Segoe UI", Font.BOLD, 14));
        error.setForeground(Color.RED);
        resultPanel.add(error);
        resultPanel.revalidate();
        resultPanel.repaint();
    }

    private void openFindSpecificDialog() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        row1.add(new JLabel("Select Date:"));
        row1.add(dateChooser);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JComboBox<ShiftBL.shiftType> shiftCombo = new JComboBox<>(ShiftBL.shiftType.values());
        row2.add(new JLabel("Shift Type:"));
        row2.add(shiftCombo);

        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JComboBox<String> driverCombo = new JComboBox<>();
        for (WorkerModel worker : viewModel.getAllDriver()) {
            driverCombo.addItem(worker.getId() + " - " + worker.getName());
        }
        row3.add(new JLabel("Driver:"));
        row3.add(driverCombo);

        JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JComboBox<String> truckCombo = new JComboBox<>();
        for (TruckModel truck : viewModel.getAllTrucks()) {
            truckCombo.addItem(truck.getLicensePlate());
        }
        row4.add(new JLabel("Truck:"));
        row4.add(truckCombo);

        panel.add(row1);
        panel.add(row2);
        panel.add(row3);
        panel.add(row4);

        int result = JOptionPane.showConfirmDialog(null, panel, "Find Specific Transport", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                Date selectedDate = dateChooser.getDate();
                if (selectedDate == null) throw new Exception("Date is required");
                LocalDate localDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                LocalDateTime dateTime = LocalDateTime.of(localDate, LocalTime.MIDNIGHT);

                ShiftBL.shiftType shiftType = (ShiftBL.shiftType) shiftCombo.getSelectedItem();
                String driver = (String) driverCombo.getSelectedItem();
                String truck = (String) truckCombo.getSelectedItem();

                String driverId = driver.split(" - ")[0];

                TransportModel transport = viewModel.getTransport(dateTime, shiftType, driverId, truck);
                if (transport != null) {
                    displayTransports(List.of(transport), "Transport Found");
                    frame.setLocationRelativeTo(null);
                    frame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "No transport found with the given details.", "Not Found", JOptionPane.WARNING_MESSAGE);
                    goBack();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Invalid input or error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                goBack();
            }
        } else {
            goBack();
        }
    }

}