package Ui.Views.ShipmentManagerScreens.AddTrasport;

import PresentationLayer.TransportMoulde.TransportModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import General.LicenseType;
import Ui.ViewModel.ShipmentManagerScreenViewModel.CreateTranpsportViewModel;
import Ui.Views.ShipmentManagerScreens.MenuScreenShipmentManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SelectWorkersScreenView {
    private final JFrame frame;
    private WorkerModel selectedWorker;
    private final Map<String, Map<String, Integer>> products;
    private final String truck;
    private final String site;
    private final String id;
    private final CreateTranpsportViewModel vm;

    public SelectWorkersScreenView(List<WorkerModel> workerModels,
                                   Map<String, Map<String, Integer>> products,
                                   String truck,
                                   String site,String id,
    CreateTranpsportViewModel vm) {
        this.vm=vm;
        this.products = products;
        this.truck = truck;
        this.site = site;
        this.id=id;

        frame = new JFrame("Select a Worker");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(Color.decode("#f9f9f9"));

        JLabel header = new JLabel("Select a Worker from the List", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        frame.add(header, BorderLayout.NORTH);

        ButtonGroup buttonGroup = new ButtonGroup();
        JPanel workerPanel = new JPanel();
        workerPanel.setLayout(new BoxLayout(workerPanel, BoxLayout.Y_AXIS));
        workerPanel.setBackground(Color.WHITE);

        for (WorkerModel worker : workerModels) {
            String licenses = worker.licenseTypes.stream()
                    .map(LicenseType::toString)
                    .collect(Collectors.joining(", "));

            String label = String.format("ID: %s | Name: %s | Branch: %s | Salary: %.2f | Licenses: [%s]",
                    worker.getId(),
                    worker.getName(),
                    worker.getBranch().getBranchName(),
                    worker.getSalary(),
                    licenses);

            JRadioButton radioButton = new JRadioButton(label);
            radioButton.setFont(new Font("Monospaced", Font.PLAIN, 13));
            radioButton.setBackground(Color.WHITE);
            buttonGroup.add(radioButton);
            workerPanel.add(radioButton);

            radioButton.addActionListener(e -> selectedWorker = worker);
        }

        JScrollPane scrollPane = new JScrollPane(workerPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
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

        JButton selectButton = new JButton("Select Worker");
        selectButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        selectButton.setBackground(new Color(0, 120, 215));
        selectButton.setForeground(Color.WHITE);
        selectButton.setFocusPainted(false);
        selectButton.setPreferredSize(new Dimension(160, 40));

        selectButton.addActionListener(e -> {
            if (selectedWorker != null) {
                TransportModel transportModel=vm.AddTransport(truck,selectedWorker.getId(),products,site);
                if(transportModel==null){
                    JOptionPane.showMessageDialog(frame, "error in create transport ", "No Selection", JOptionPane.WARNING_MESSAGE);
                }
                frame.dispose();
                new MenuScreenShipmentManager(id);
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a worker from the list.", "No Selection", JOptionPane.WARNING_MESSAGE);
            }
        });

        bottomPanel.add(backButton);
        bottomPanel.add(selectButton);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public WorkerModel getSelectedWorker() {
        return selectedWorker;
    }
}