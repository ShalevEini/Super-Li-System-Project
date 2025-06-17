package Ui.Views.ShipmentManagerScreens;

import Ui.ViewModel.ShipmentManagerScreenViewModel.ShowAllTheSiteDriverTruckItemScreenViewModel;
import PresentationLayer.TransportMoulde.ItemModel;
import PresentationLayer.TransportMoulde.SiteModel;
import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import PresentationLayer.WorkerMoudle.RoleModel;
import General.LicenseType;
import Ui.Views.StoreManager.StoreManagerScreenMenu;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class ShowAllTheSiteDriverTruckItemScreenView {
    private final JFrame frame;
    private final ShowAllTheSiteDriverTruckItemScreenViewModel viewModel;
    private final JPanel resultPanel = new JPanel();

    public ShowAllTheSiteDriverTruckItemScreenView(String id, String option,int type) {
        this.viewModel = new ShowAllTheSiteDriverTruckItemScreenViewModel();
        frame = new JFrame("View: " + option);
        frame.setSize(900, 650);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(resultPanel);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Results"));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            if(type==1){
                new MenuScreenShipmentManager(id);
            }else {
                new StoreManagerScreenMenu("1");
            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backButton);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        showData(option.toLowerCase());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void showData(String option) {
        resultPanel.removeAll();

        switch (option) {
            case "items":
                List<ItemModel> items = viewModel.getAllTheItems();
                if (items == null || items.isEmpty()) {
                    showMessage("No items found.");
                    return;
                }
                for (ItemModel item : items) {
                    resultPanel.add(createItemCard(item));
                }
                break;

            case "sites":
                List<SiteModel> sites = viewModel.getAllTheSites();
                if (sites == null || sites.isEmpty()) {
                    showMessage("No sites found.");
                    return;
                }
                for (SiteModel site : sites) {
                    resultPanel.add(createSiteCard(site));
                }
                break;

            case "drivers":
                List<WorkerModel> drivers = viewModel.getAllDriver();
                if (drivers == null || drivers.isEmpty()) {
                    showMessage("No drivers found.");
                    return;
                }
                for (WorkerModel driver : drivers) {
                    resultPanel.add(createDriverCard(driver));
                }
                break;

            case "trucks":
                List<TruckModel> trucks = viewModel.getAllTrucks();
                if (trucks == null || trucks.isEmpty()) {
                    showMessage("No trucks found.");
                    return;
                }
                for (TruckModel truck : trucks) {
                    resultPanel.add(createTruckCard(truck));
                }
                break;

            default:
                showMessage("Invalid option: " + option + "\nUse: items, sites, drivers, trucks.");
                break;
        }

        resultPanel.revalidate();
        resultPanel.repaint();
    }

    private void showMessage(String message) {
        JLabel label = new JLabel(message);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        resultPanel.add(label);
    }

    // ========== Cards ==========

    private JPanel createItemCard(ItemModel item) {
        JPanel panel = createCardPanel(new Color(230, 250, 255));
        panel.add(createLabel("Name: " + item.getName()));
        panel.add(createLabel("Weight: " + item.getWeight() + " kg"));
        return panel;
    }

    private JPanel createSiteCard(SiteModel site) {
        JPanel panel = createCardPanel(new Color(240, 255, 240));
        panel.add(createLabel("Address: " + site.getAddress()));
        panel.add(createLabel("Contact Person: " + site.getContactPerson()));
        panel.add(createLabel("Phone Number: " + site.getPhoneNumber()));
        return panel;
    }

    private JPanel createTruckCard(TruckModel truck) {
        JPanel panel = createCardPanel(new Color(255, 240, 245));
        panel.add(createLabel("License Plate: " + truck.getLicensePlate()));
        panel.add(createLabel("Model: " + truck.getModel()));
        panel.add(createLabel("Max Weight: " + truck.getMaxWeight() + " kg"));
        panel.add(createLabel("Truck Weight: " + truck.getTruckWeight() + " kg"));
        panel.add(createLabel("Required Licenses: " + formatLicenseList(truck.getLicensesRequired())));
        return panel;
    }

    private JPanel createDriverCard(WorkerModel worker) {
        JPanel panel = createCardPanel(new Color(255, 250, 230));
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        panel.add(createLabel("ID: " + worker.getId()));
        panel.add(createLabel("Name: " + worker.getName()));
        panel.add(createLabel("Branch: " + worker.getBranch().getBranchName()));
        panel.add(createLabel("Salary: " + worker.getSalary() + " ₪"));
        panel.add(createLabel("Terms: " + worker.getTermsOfEmployment()));
        panel.add(createLabel("Deal Start: " + sdf.format(worker.getDealStartDate())));
        if (worker.getRoles() != null && !worker.getRoles().isEmpty()) {
            panel.add(createLabel("Roles: " + formatRoles(worker.getRoles())));
        }
        if (worker.licenseTypes != null && !worker.licenseTypes.isEmpty()) {
            panel.add(createLabel("Licenses: " + formatLicenseList(worker.licenseTypes)));
        }
        return panel;
    }

    // ========== Helpers ==========

    private JPanel createCardPanel(Color background) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(background);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.GRAY, 1, true),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        card.setMaximumSize(new Dimension(850, Integer.MAX_VALUE));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        return card;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 14));
        label.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
        return label;
    }

    private String formatRoles(List<RoleModel> roles) {
        return String.join(", ", roles.stream().map(RoleModel::getRoleName).toList());
    }

    private String formatLicenseList(List<LicenseType> licenses) {
        return String.join(", ", licenses.stream().map(Enum::name).toList());
    }
}
