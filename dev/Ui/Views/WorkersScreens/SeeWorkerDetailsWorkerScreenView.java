package Ui.Views.WorkersScreens;

import PresentationLayer.WorkerMoudle.WorkerModel;
import Ui.ViewModel.WorkerPakcage.WorkerViewModel;
import Ui.Views.Driver.DriverScreenView;
import Ui.Views.ShiftManager.ShiftManagerScreenView;
import Ui.Views.ShiftManagerDriver.DriverShiftManager;
import Ui.Views.Worker.WorkerScreen;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SeeWorkerDetailsWorkerScreenView {
    private final JFrame frame;
    private final WorkerViewModel viewModel;
    private final String workerId;
    private String type;
    public SeeWorkerDetailsWorkerScreenView(String workerId,String type) {
        this.workerId = workerId;
        this.viewModel = new WorkerViewModel();
        this.type = type;
        this.frame = new JFrame("All Worker Details");

        buildUI();
    }

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLayout(new BorderLayout(10, 10));

        JLabel header = new JLabel("All Worker Details", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(header, BorderLayout.NORTH);

        JTextArea workerTextArea = new JTextArea();
        workerTextArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        workerTextArea.setEditable(false);

        List<WorkerModel> workers = viewModel.SeeWorkerDetails();
        if (workers != null && !workers.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (WorkerModel worker : workers) {
                sb.append(worker.toString()).append("\n--------------------------\n");
            }
            workerTextArea.setText(sb.toString());
        } else {
            workerTextArea.setText("No worker details found.");
        }

        JScrollPane scrollPane = new JScrollPane(workerTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            if(type.equals("Shift manager")){
                new ShiftManagerScreenView(workerId);
            }
            else if(type.equals("Worker")){
                new WorkerScreen(workerId);
            } else if (type.equals("Driver")) {
                new DriverScreenView(workerId);
            }
            else if(type.equals("Shift manager and Driver"))
            {
                new DriverShiftManager(workerId);
            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backButton);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
