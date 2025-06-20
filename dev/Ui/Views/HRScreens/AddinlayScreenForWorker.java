package Ui.Views.HRScreens;

import Ui.ViewModel.HRScreenViewModel.AddInlay;
import PresentationLayer.WorkerMoudle.WorkerModel;
import DomainLayer.Shift.ShiftBL;
import Ui.Views.Inventory.InventoryMenu;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class AddinlayScreenForWorker extends JFrame {
    private final AddInlay viewModel;

    public AddinlayScreenForWorker() {
        this.viewModel = new AddInlay();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Add Inlay for Worker");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Select Worker, Date and Shift", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel, BorderLayout.NORTH);

        // טופס קלט
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        JLabel workerLabel = new JLabel("Worker:");
        JComboBox<String> workerComboBox = new JComboBox<>();
        JLabel shiftLabel = new JLabel("Shift Type:");
        JComboBox<ShiftBL.shiftType> shiftComboBox = new JComboBox<>(ShiftBL.shiftType.values());
        JLabel dateLabel = new JLabel("Date:");
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDate(new Date());

        // טען עובדים
        List<WorkerModel> workers = viewModel.getAllTheWorkers();
        for (WorkerModel w : workers) {
            workerComboBox.addItem(w.getId() + " - " + w.getName());
        }

        formPanel.add(workerLabel);
        formPanel.add(workerComboBox);
        formPanel.add(shiftLabel);
        formPanel.add(shiftComboBox);
        formPanel.add(dateLabel);
        formPanel.add(dateChooser);
        add(formPanel, BorderLayout.CENTER);

        // כפתורים
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Inlay");
        JButton backButton = new JButton("Back");

        addButton.addActionListener(e -> {
            Date date = dateChooser.getDate();
            ShiftBL.shiftType shift = (ShiftBL.shiftType) shiftComboBox.getSelectedItem();
            String selectedWorker = (String) workerComboBox.getSelectedItem();

            if (selectedWorker == null || date == null || shift == null) {
                JOptionPane.showMessageDialog(this, "All fields must be selected.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String workerId = selectedWorker.split(" - ")[0]; // extract ID
            WorkerModel result = viewModel.AddInlay(date, shift, workerId);

            if (result != null) {
                JOptionPane.showMessageDialog(this, "Inlay added successfully for " + result.getName());
                dispose();
                new MenuScreenHR("1");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add inlay.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            new MenuScreenHR("1");
        });

        buttonPanel.add(addButton);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
