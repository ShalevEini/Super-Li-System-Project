package Ui.Views.HRScreens;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Ui.ViewModel.HRScreenViewModel.SwitchWorkerShiftsScreenViewModel;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class SwitchWorkerShiftsScreenView {
    private final JFrame frame;
    private final SwitchWorkerShiftsScreenViewModel viewModel;
    private final String hrId;

    private JComboBox<String> id1Combo;
    private JComboBox<String> id2Combo;
    private final Map<String, WorkerModel> workerMap = new HashMap<>();

    private JComboBox<ShiftBL.shiftType> shift1Combo;
    private JComboBox<ShiftBL.shiftType> shift2Combo;

    private JDateChooser dateChooser1;
    private JDateChooser dateChooser2;

    private JLabel messageLabel;

    public SwitchWorkerShiftsScreenView(String hrId) {
        this.hrId = hrId;
        this.viewModel = new SwitchWorkerShiftsScreenViewModel();
        this.frame = new JFrame("Switch Worker Shifts");
        show();
    }

    private void show() {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(600, 450);
        frame.setLayout(new BorderLayout());

        messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);
        frame.add(messageLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Load workers
        populateWorkerMap();

        // Worker 1
        formPanel.add(new JLabel("Worker 1:"));
        id1Combo = new JComboBox<>(workerMap.keySet().toArray(new String[0]));
        formPanel.add(id1Combo);

        formPanel.add(new JLabel("Date 1:"));
        dateChooser1 = new JDateChooser();
        dateChooser1.setDateFormatString("dd/MM/yyyy");
        formPanel.add(dateChooser1);

        formPanel.add(new JLabel("Shift 1 Type:"));
        shift1Combo = new JComboBox<>(ShiftBL.shiftType.values());
        formPanel.add(shift1Combo);

        // Worker 2
        formPanel.add(new JLabel("Worker 2:"));
        id2Combo = new JComboBox<>(workerMap.keySet().toArray(new String[0]));
        formPanel.add(id2Combo);

        formPanel.add(new JLabel("Date 2:"));
        dateChooser2 = new JDateChooser();
        dateChooser2.setDateFormatString("dd/MM/yyyy");
        formPanel.add(dateChooser2);

        formPanel.add(new JLabel("Shift 2 Type:"));
        shift2Combo = new JComboBox<>(ShiftBL.shiftType.values());
        formPanel.add(shift2Combo);

        // Buttons
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(hrId);
        });

        JButton switchButton = new JButton("Switch");
        switchButton.addActionListener(e -> handleSwitch());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(switchButton);

        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void populateWorkerMap() {
        List<WorkerModel> workers = viewModel.getAllTheWorker();
        if (workers != null) {
            for (WorkerModel worker : workers) {
                String display = worker.getId() + " - " + worker.getName();
                workerMap.put(display, worker);
            }
        }
    }

    private void handleSwitch() {
        try {
            String key1 = (String) id1Combo.getSelectedItem();
            String key2 = (String) id2Combo.getSelectedItem();

            if (key1 == null || key2 == null) {
                messageLabel.setText("Please select both workers.");
                return;
            }

            WorkerModel w1 = workerMap.get(key1);
            WorkerModel w2 = workerMap.get(key2);

            if (w1 == null || w2 == null) {
                messageLabel.setText("Invalid worker selection.");
                return;
            }

            Date date1 = dateChooser1.getDate();
            Date date2 = dateChooser2.getDate();
            ShiftBL.shiftType shift1 = (ShiftBL.shiftType) shift1Combo.getSelectedItem();
            ShiftBL.shiftType shift2 = (ShiftBL.shiftType) shift2Combo.getSelectedItem();

            if (date1 == null || date2 == null) {
                messageLabel.setText("Please select both dates.");
                return;
            }

            List<WorkerModel> result = viewModel.SwitchWorkerShifts(
                    date1, shift1,
                    date2, shift2,
                    w1.getId(), w2.getId()
            );

            if (result != null) {
                messageLabel.setForeground(new Color(0, 128, 0));
                messageLabel.setText("Shifts switched successfully.");
            } else {
                messageLabel.setForeground(Color.RED);
                messageLabel.setText("Failed to switch shifts.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("An error occurred during switching.");
        }
    }
}
