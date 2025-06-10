package Ui.Views.WorkersScreens;

import PresentationLayer.TransportMoulde.TransportModel;
import Ui.ViewModel.WorkerPakcage.WorkerViewModel;
import Ui.Views.Driver.DriverScreenView;
import Ui.Views.ShiftManager.ShiftManagerScreenView;
import Ui.Views.ShiftManagerDriver.DriverShiftManager;
import Ui.Views.Worker.WorkerScreen;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ShowAllTransportScreenView {
    private final JFrame frame;
    private final WorkerViewModel viewModel;
    private final String id;
    private final int type; // 1 = future, 2 = completed
    private String typs;
    public ShowAllTransportScreenView(String id, int type,String typs) {
        this.typs=typs;
        this.id = id;
        this.type = type;
        this.viewModel = new WorkerViewModel();
        this.frame = new JFrame(type == 1 ? "Future Transports" : "Completed Transports");
        buildUI();
    }

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout(10, 10));

        JLabel header = new JLabel(type == 1 ? "Future Transports" : "Completed Transports", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(header, BorderLayout.NORTH);

        JTextArea transportTextArea = new JTextArea();
        transportTextArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        transportTextArea.setEditable(false);

        List<TransportModel> transports = (type == 1)
                ? viewModel.getAllTheFutureTransports()
                : viewModel.getAllTheComplitedTransports();

        if (transports != null && !transports.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (TransportModel transport : transports) {
                sb.append(transport.toString()).append("\n--------------------------\n");
            }
            transportTextArea.setText(sb.toString());
        } else {
            transportTextArea.setText("No transports found.");
        }

        JScrollPane scrollPane = new JScrollPane(transportTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            if(typs.equals("Shift manager")){
                new ShiftManagerScreenView(id);
            }
            else if(typs.equals("Worker")){
                new WorkerScreen(id);
            } else if (typs.equals("Driver")) {
                new DriverScreenView(id);
            }
            else if(typs.equals("Shift manager and Driver"))
            {
                new DriverShiftManager(id);
            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backButton);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
