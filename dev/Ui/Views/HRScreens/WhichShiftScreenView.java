package Ui.Views.HRScreens;

import PresentationLayer.WorkerMoudle.ShiftModel;
import Service.WorkerMoudle.Result;
import Ui.ViewModel.HRScreenViewModel.TryToAssignWorkerToShiftScreenViewModel;
import com.toedter.calendar.JDateChooser;
import DomainLayer.Shift.ShiftBL;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class WhichShiftScreenView {
    private final JFrame frame;
    private JTextField branchField;
    private JDateChooser dateChooser;
    private JComboBox<ShiftBL.shiftType> shiftTypeCombo;
    private JLabel messageLabel;
    private String id;

    public WhichShiftScreenView(String id) {
        this.frame = new JFrame("Select Shift");
        this.id = id;
        buildUI();
    }

    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);
        frame.add(messageLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        formPanel.add(new JLabel("Branch:"));
        branchField = new JTextField();
        formPanel.add(branchField);

        formPanel.add(new JLabel("Date:"));
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        formPanel.add(dateChooser);

        formPanel.add(new JLabel("Shift Type:"));
        shiftTypeCombo = new JComboBox<>(ShiftBL.shiftType.values());
        formPanel.add(shiftTypeCombo);

        // כפתור שליחה
        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> handleSubmit());

        // כפתור חזור
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(id);
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(submitButton);

        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleSubmit() {
        String branch = branchField.getText().trim();
        Date date = dateChooser.getDate();
        ShiftBL.shiftType selectedShift = (ShiftBL.shiftType) shiftTypeCombo.getSelectedItem();

        if (branch.isEmpty() || date == null || selectedShift == null) {
            messageLabel.setText("Please fill all fields.");
            return;
        }
        TryToAssignWorkerToShiftScreenViewModel vm = new TryToAssignWorkerToShiftScreenViewModel(date, selectedShift, branch);
        ShiftModel shiftModel = vm.getShiftModel();
        Result<Boolean> result = vm.isSubmit();
        if (shiftModel == null) {
            JOptionPane.showMessageDialog(frame, "No such shift exists!", "Error", JOptionPane.ERROR_MESSAGE);
        } else if (result.getData()) {
            JOptionPane.showMessageDialog(frame, "The shift is already submitted!", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            frame.dispose();
            new tryToAssignWorkerToShiftScreenView(date, selectedShift, branch, id);
        }
    }
}
