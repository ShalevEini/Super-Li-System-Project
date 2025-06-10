package Ui.Views.ShipmentManagerScreens;

import General.LicenseType;
import PresentationLayer.TransportMoulde.ItemModel;
import PresentationLayer.TransportMoulde.SiteModel;
import PresentationLayer.TransportMoulde.TruckModel;
import Ui.ViewModel.ShipmentManagerScreenViewModel.AddItemTruckSiteScreenViewModel;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AddItemTruckSiteScreenView {
    private final JFrame frame;
    private final AddItemTruckSiteScreenViewModel viewModel;
    private final String id;
    private final JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
    private final JTextArea resultArea = new JTextArea(3, 40);
    private JComboBox<String> removeItemComboBox;
    private JComboBox<String> removeSiteComboBox;
    private JComboBox<String> removeTruckComboBox;

    public AddItemTruckSiteScreenView(String id, int choice) {
        this.id = id;
        this.viewModel = new AddItemTruckSiteScreenViewModel();

        frame = new JFrame("Manage Items, Trucks, and Sites");
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Operation #" + choice, SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(title, BorderLayout.NORTH);

        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setMargin(new Insets(10, 10, 10, 10));
        resultArea.setPreferredSize(new Dimension(500, 60));

        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createTitledBorder("Status"));
        resultPanel.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenShipmentManager(id);
        });

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> handleSubmit(choice));

        buttonPanel.add(backButton);
        buttonPanel.add(submitButton);

        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(resultPanel, BorderLayout.SOUTH);
        frame.add(buttonPanel, BorderLayout.PAGE_END);

        buildForm(choice);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void buildForm(int choice) {
        formPanel.removeAll();

        switch (choice) {
            case 1 -> {
                formPanel.add(new JLabel("License Plate:"));
                formPanel.add(new JTextField());
                formPanel.add(new JLabel("Model:"));
                formPanel.add(new JTextField());
                formPanel.add(new JLabel("Max Weight:"));
                formPanel.add(new JTextField());
                formPanel.add(new JLabel("Truck Weight:"));
                formPanel.add(new JTextField());
                formPanel.add(new JLabel("License Types:"));
                JPanel licensePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                licensePanel.setName("licensePanel");
                JCheckBox a = new JCheckBox("TypeA");
                JCheckBox b = new JCheckBox("TypeB");
                JCheckBox c = new JCheckBox("TypeC");
                JCheckBox d = new JCheckBox("TypeD");
                licensePanel.add(a);
                licensePanel.add(b);
                licensePanel.add(c);
                licensePanel.add(d);
                formPanel.add(licensePanel);
            }
            case 2 -> {
                formPanel.add(new JLabel("Select Truck to Remove:"));
                removeTruckComboBox = new JComboBox<>();
                List<TruckModel> allTrucks = viewModel.getAllTrucks();
                if (allTrucks != null) {
                    for (TruckModel truck : allTrucks) {
                        removeTruckComboBox.addItem(truck.getLicensePlate());
                    }
                }
                formPanel.add(removeTruckComboBox);
            }
            case 3 -> {
                formPanel.add(new JLabel("Item Name:"));
                formPanel.add(new JTextField());
                formPanel.add(new JLabel("Item Weight:"));
                formPanel.add(new JTextField());
            }
            case 4 -> {
                formPanel.add(new JLabel("Item Name to Remove:"));
                removeItemComboBox = new JComboBox<>();
                List<ItemModel> allItems = viewModel.getAllItems();
                if (allItems != null) {
                    for (ItemModel item : allItems) {
                        removeItemComboBox.addItem(item.getName());
                    }
                }
                formPanel.add(removeItemComboBox);
            }
            case 5 -> {
                formPanel.add(new JLabel("Site Address:"));
                formPanel.add(new JTextField());
                formPanel.add(new JLabel("Phone Number:"));
                formPanel.add(new JTextField());
                formPanel.add(new JLabel("Contact Person:"));
                formPanel.add(new JTextField());
            }
            case 6 -> {
                formPanel.add(new JLabel("Select Site to Remove:"));
                removeSiteComboBox = new JComboBox<>();
                List<SiteModel> allSites = viewModel.getAllTheSites();
                if (allSites != null) {
                    for (SiteModel site : allSites) {
                        removeSiteComboBox.addItem(site.getAddress());
                    }
                }
                formPanel.add(removeSiteComboBox);
            }
            default -> resultArea.setText("Invalid choice. Must be 1–6.");
        }

        formPanel.revalidate();
        formPanel.repaint();
    }

    private void handleSubmit(int choice) {
        Component[] components = formPanel.getComponents();

        try {
            switch (choice) {
                case 1 -> {
                    String plate = ((JTextField) components[1]).getText();
                    String model = ((JTextField) components[3]).getText();
                    double maxWeight = Double.parseDouble(((JTextField) components[5]).getText());
                    double truckWeight = Double.parseDouble(((JTextField) components[7]).getText());
                    JPanel licensePanel = (JPanel) components[9];
                    List<LicenseType> licenses = new ArrayList<>();
                    for (Component comp : licensePanel.getComponents()) {
                        if (comp instanceof JCheckBox cb && cb.isSelected()) {
                            switch (cb.getText()) {
                                case "TypeA" -> licenses.add(LicenseType.A);
                                case "TypeB" -> licenses.add(LicenseType.B);
                                case "TypeC" -> licenses.add(LicenseType.C);
                                case "TypeD" -> licenses.add(LicenseType.D);
                            }
                        }
                    }
                    if (licenses.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "You must select at least one license type.", "ERROR", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                    TruckModel result = viewModel.addTruck(plate, model, maxWeight, licenses, truckWeight);
                    if (result != null) {
                        JOptionPane.showMessageDialog(frame, "Truck added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                        frame.dispose();
                        new MenuScreenShipmentManager(id);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to add truck.", "ERROR", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                case 2 -> {
                    String plate = (String) removeTruckComboBox.getSelectedItem();
                    TruckModel result = viewModel.removeTruck(plate);
                    if (result != null) {
                        JOptionPane.showMessageDialog(frame, "Truck removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                        frame.dispose();
                        new MenuScreenShipmentManager(id);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to remove truck.", "ERROR", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                case 3 -> {
                    String name = ((JTextField) components[1]).getText();
                    double weight = Double.parseDouble(((JTextField) components[3]).getText());
                    ItemModel result = viewModel.addItem(name, weight);
                    if (result != null) {
                        JOptionPane.showMessageDialog(frame, "Item added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                        frame.dispose();
                        new MenuScreenShipmentManager(id);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to add item.", "ERROR", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                case 4 -> {
                    String name = (String) removeItemComboBox.getSelectedItem();
                    ItemModel result = viewModel.removeItem(name);
                    if (result != null) {
                        JOptionPane.showMessageDialog(frame, "Item removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                        frame.dispose();
                        new MenuScreenShipmentManager(id);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to remove item.", "ERROR", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                case 5 -> {
                    String address = ((JTextField) components[1]).getText();
                    String phone = ((JTextField) components[3]).getText();
                    String contact = ((JTextField) components[5]).getText();
                    SiteModel result = viewModel.addSite(address, phone, contact);
                    if (result != null) {
                        JOptionPane.showMessageDialog(frame, "Site added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                        frame.dispose();
                        new MenuScreenShipmentManager(id);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to add site.", "ERROR", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                case 6 -> {
                    String address = (String) removeSiteComboBox.getSelectedItem();
                    SiteModel result = viewModel.removeSite(address);
                    if (result != null) {
                        JOptionPane.showMessageDialog(frame, "Site removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                        frame.dispose();
                        new MenuScreenShipmentManager(id);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to remove site.", "ERROR", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                default -> showError("Invalid choice.");
            }
        } catch (Exception e) {
            showError("Error: " + e.getMessage());
        }
    }

    private void showError(String message) {
        resultArea.setText(message);
        resultArea.repaint();
        resultArea.getParent().revalidate();
    }
}