package Ui.Views.HRScreens;

import Ui.ViewModel.HRScreenViewModel.RemoveWorkerScreenHRViewModel;
import PresentationLayer.WorkerMoudle.WorkerModel;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FireWorkerScreenHRView {
    private final JFrame frame;
    private final RemoveWorkerScreenHRViewModel viewModel;
    private final JLabel messageLabel;
    private final String hrId;
    private final JComboBox<String> workerComboBox;
    private final Map<String, WorkerModel> workerMap = new HashMap<>();

    public FireWorkerScreenHRView(String hrId) {
        this.hrId = hrId;
        this.viewModel = new RemoveWorkerScreenHRViewModel();
        this.frame = new JFrame("Fire Worker");

        frame.setSize(450, 250);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Message Label
        messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);
        frame.add(messageLabel, BorderLayout.NORTH);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        inputPanel.add(new JLabel("Select Worker to Fire:"));
        workerComboBox = new JComboBox<>();
        populateWorkerComboBox();
        inputPanel.add(workerComboBox);

        frame.add(inputPanel, BorderLayout.CENTER);

        // Buttons Panel
        JButton fireButton = new JButton("Fire");
        fireButton.addActionListener(e -> handleFireWorker());

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(hrId); // חזרה לתפריט HR
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(fireButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void populateWorkerComboBox() {
        List<WorkerModel> workers = viewModel.getAllTheWorker();
        if (workers != null) {
            for (WorkerModel worker : workers) {
                String display = worker.getId() + " - " + worker.getName();
                workerMap.put(display, worker);
                workerComboBox.addItem(display);
            }
        }
    }

    private void handleFireWorker() {
        String selectedKey = (String) workerComboBox.getSelectedItem();
        if (selectedKey == null || !workerMap.containsKey(selectedKey)) {
            messageLabel.setText("Please select a worker.");
            return;
        }

        WorkerModel selected = workerMap.get(selectedKey);

        if (selected.getId().equals(hrId)) {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("You cannot fire yourself.");
            return;
        }

        WorkerModel removed = viewModel.FireWorker(selected.getId());
        if (removed != null) {
            messageLabel.setForeground(new Color(0, 128, 0));
            messageLabel.setText("Worker fired successfully.");
            frame.dispose();
            new MenuScreenHR(hrId);
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("Could not fire the selected worker.");
        }
    }
}
