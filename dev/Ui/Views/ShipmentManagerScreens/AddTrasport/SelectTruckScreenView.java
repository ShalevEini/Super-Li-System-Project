package Ui.Views.ShipmentManagerScreens;

import PresentationLayer.TransportMoulde.TruckModel;
import PresentationLayer.TransportMoulde.SiteModel;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.WorkerMoudle.Result;
import Ui.ViewModel.ShipmentManagerScreenViewModel.CreateTranpsportViewModel;
import Ui.Views.ShipmentManagerScreens.AddTrasport.SelectWorkersScreenView;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SelectTruckScreenView {
    private final JFrame frame;
    private final String id;
    private CreateTranpsportViewModel viewModel;
    private Map<String,Map<String,Integer>> products;

    public SelectTruckScreenView(List<TruckModel> truckModels, List<SiteModel> siteModels, String id, CreateTranpsportViewModel viewModel, Map<String,Map<String,Integer>> products) {
        this.id = id;
        this.viewModel=viewModel;
        this.products=products;
        frame = new JFrame("Select a Truck and Site");
        frame.setSize(700, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel header = new JLabel("Select a Truck and Destination Site", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.add(header, BorderLayout.NORTH);

        String[] truckOptions = truckModels.stream().map(truck ->
                String.format("Plate: %s | Model: %s | Max Weight: %.2f kg | Truck Weight: %.2f kg | Licenses: %s",
                        truck.getLicensePlate(),
                        truck.getModel(),
                        truck.getMaxWeight(),
                        truck.getTruckWeight(),
                        truck.getLicensesRequired().toString())
        ).toArray(String[]::new);

        String[] siteOptions = siteModels.stream().map(site ->
                String.format("Address: %s | Contact: %s | Phone: %s",
                        site.getAddress(),
                        site.getContactPerson(),
                        site.getPhoneNumber())
        ).toArray(String[]::new);

        JComboBox<String> truckComboBox = new JComboBox<>(truckOptions);
        truckComboBox.setFont(new Font("Monospaced", Font.PLAIN, 14));
        truckComboBox.setMaximumRowCount(10);

        JComboBox<String> siteComboBox = new JComboBox<>(siteOptions);
        siteComboBox.setFont(new Font("Monospaced", Font.PLAIN, 14));
        siteComboBox.setMaximumRowCount(10);

        JPanel centerPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        centerPanel.add(new JLabel("Select Truck:"));
        centerPanel.add(truckComboBox);
        centerPanel.add(new JLabel("Select Site:"));
        centerPanel.add(siteComboBox);

        frame.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 14));
        backButton.setFocusPainted(false);
        backButton.setPreferredSize(new Dimension(120, 35));
        backButton.addActionListener(e -> {
         frame.dispose();
         new MenuScreenShipmentManager(id);
        });

        JButton selectButton = new JButton("Select Truck and Site");
        selectButton.setFont(new Font("Arial", Font.BOLD, 16));
        selectButton.setBackground(new Color(70, 130, 180));
        selectButton.setForeground(Color.WHITE);
        selectButton.setFocusPainted(false);
        selectButton.setPreferredSize(new Dimension(220, 40));

        selectButton.addActionListener(e -> {
            int selectedTruckIndex = truckComboBox.getSelectedIndex();
            int selectedSiteIndex = siteComboBox.getSelectedIndex();
            if (selectedTruckIndex >= 0 && selectedSiteIndex >= 0) {
                TruckModel selectedTruck = truckModels.get(selectedTruckIndex);
                SiteModel selectedSite = siteModels.get(selectedSiteIndex);
                String isSite=viewModel.getBranchAddress(selectedSite.getAddress());
                List<String> branches=getBranches();
                if(isSite!=null){
                    if(!branches.contains(isSite)){
                        branches.add(isSite);
                    }
                }
                List<WorkerModel> workerModels=viewModel.getAvailableWorker(branches,selectedTruck.getLicensePlate());
                if(workerModels.isEmpty()){
                    JOptionPane.showMessageDialog(frame, "you do not have worker to do the transport", "Incomplete Selection", JOptionPane.WARNING_MESSAGE);
                    frame.dispose();
                    new MenuScreenShipmentManager(id);
                }else {
                    frame.dispose();
                    new SelectWorkersScreenView(workerModels,products,selectedTruck.getLicensePlate(),selectedSite.getAddress(),id,viewModel);
                }

            } else {
                JOptionPane.showMessageDialog(frame, "Please select both a truck and a site.", "Incomplete Selection", JOptionPane.WARNING_MESSAGE);
            }

        });

        bottomPanel.add(backButton);
        bottomPanel.add(selectButton);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    public List<String> getBranches(){
        List<String>branches=new ArrayList<>();
        for(Map.Entry<String,Map<String,Integer>> entry:products.entrySet()){
            branches.add(entry.getKey());
        }
        return branches;
    }
}
