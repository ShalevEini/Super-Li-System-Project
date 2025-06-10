package Ui.Views.HRScreens;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.ShiftModel;
import Ui.ViewModel.HRScreenViewModel.DeleteShiftScreenViewModel;
import Ui.ViewModel.HRScreenViewModel.WhichShiftScreenViewModel;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeleteShiftScreenView {
    private final JFrame frame;
    private final DeleteShiftScreenViewModel viewModel;
    private final JDateChooser dateChooser = new JDateChooser();
    private final JComboBox<String> branchComboBox = new JComboBox<>();
    private final JComboBox<ShiftBL.shiftType> shiftTypeBox = new JComboBox<>(ShiftBL.shiftType.values());
    private final Map<String, BranchModel> branchMap = new HashMap<>();

    public DeleteShiftScreenView(String hrId) {
        viewModel = new DeleteShiftScreenViewModel();
        frame = new JFrame("Delete Shift");
        frame.setSize(400, 280);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Load branch names into comboBox
        populateBranchComboBox();

        // Branch input
        formPanel.add(new JLabel("Branch:"));
        formPanel.add(branchComboBox);

        // Date input
        formPanel.add(new JLabel("Date:"));
        dateChooser.setDateFormatString("dd/MM/yyyy");
        formPanel.add(dateChooser);

        // Shift type dropdown
        formPanel.add(new JLabel("Shift Type:"));
        formPanel.add(shiftTypeBox);

        // Buttons
        JButton deleteButton = new JButton("Delete Shift");
        JButton cancelButton = new JButton("Cancel");

        deleteButton.addActionListener(e -> {
            String branch = (String) branchComboBox.getSelectedItem();
            Date selectedDate = dateChooser.getDate();
            ShiftBL.shiftType shiftType = (ShiftBL.shiftType) shiftTypeBox.getSelectedItem();

            if (branch == null || branch.isEmpty() || selectedDate == null) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                ShiftModel result = viewModel.DeleteShift(selectedDate, shiftType, branch);
                if (result != null) {
                    JOptionPane.showMessageDialog(frame, "Shift deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to delete shift.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                frame.dispose();
                new MenuScreenHR(hrId);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error deleting shift: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(hrId);
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(cancelButton);
        buttonPanel.add(deleteButton);

        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void populateBranchComboBox() {
        WhichShiftScreenViewModel view=new WhichShiftScreenViewModel();
        List<BranchModel> branches = view.getBranches();
        if (branches != null) {
            for (BranchModel branch : branches) {
                String name = branch.getBranchName();
                branchMap.put(name, branch);
                branchComboBox.addItem(name);
            }
        } else {
            branchComboBox.addItem("Failed to load branches");
            branchComboBox.setEnabled(false);
        }
    }
}
