package Ui.Views.HRScreens;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.RoleModel;
import PresentationLayer.WorkerMoudle.ShiftModel;
import Ui.ViewModel.HRScreenViewModel.AddShiftScreenViewModel;
import Ui.ViewModel.HRScreenViewModel.WhichShiftScreenViewModel;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class AddShiftScreenView {
    private final JFrame frame;
    private final AddShiftScreenViewModel viewModel;
    private final JDateChooser dateChooser = new JDateChooser();
    private final JTextField timeField = new JTextField();
    private final JComboBox<ShiftBL.shiftType> shiftTypeBox = new JComboBox<>(ShiftBL.shiftType.values());
    private final Map<String, JTextField> roleFields = new HashMap<>();
    private final JComboBox<String> branchComboBox = new JComboBox<>();
    private final Map<String, BranchModel> branchMap = new HashMap<>();

    public AddShiftScreenView(String hrId) {
        viewModel = new AddShiftScreenViewModel();
        frame = new JFrame("Add Shift");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Load branch names
        populateBranchComboBox();

        // General details
        formPanel.add(new JLabel("Branch:"));
        formPanel.add(branchComboBox);

        formPanel.add(new JLabel("Date:"));
        dateChooser.setDateFormatString("dd/MM/yyyy");
        formPanel.add(dateChooser);

        formPanel.add(new JLabel("Shift Type:"));
        formPanel.add(shiftTypeBox);

        formPanel.add(new JLabel("Shift Duration (Hours):"));
        formPanel.add(timeField);

        // Roles input
        JPanel rolesPanel = new JPanel();
        rolesPanel.setLayout(new BoxLayout(rolesPanel, BoxLayout.Y_AXIS));
        rolesPanel.setBorder(BorderFactory.createTitledBorder("How many workers per role"));

        List<RoleModel> roles = viewModel.getAllTheRoles();
        if (roles != null) {
            for (RoleModel role : roles) {
                JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
                JLabel roleLabel = new JLabel(role.getRoleName() + ":");
                JTextField countField = new JTextField(5);
                row.add(roleLabel);
                row.add(countField);
                rolesPanel.add(row);
                roleFields.put(role.getRoleName(), countField);
            }
        } else {
            rolesPanel.add(new JLabel("Failed to load roles."));
        }

        // Buttons
        JButton addButton = new JButton("Add Shift");
        JButton cancelButton = new JButton("Cancel");

        addButton.addActionListener(e -> handleAddShift(hrId));
        cancelButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(hrId);
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(cancelButton);
        buttonPanel.add(addButton);

        frame.add(formPanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(rolesPanel), BorderLayout.CENTER);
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

    private void handleAddShift(String hrId) {
        String branch = (String) branchComboBox.getSelectedItem();
        Date date = dateChooser.getDate();
        String timeText = timeField.getText().trim();
        ShiftBL.shiftType shiftType = (ShiftBL.shiftType) shiftTypeBox.getSelectedItem();

        if (branch == null || date == null || timeText.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill all fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double duration;
        try {
            duration = Double.parseDouble(timeText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Duration must be a number.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Dictionary<String, Integer> howMany = new Hashtable<>();
        for (Map.Entry<String, JTextField> entry : roleFields.entrySet()) {
            String role = entry.getKey();
            String value = entry.getValue().getText().trim();
            if (!value.isEmpty()) {
                try {
                    int count = Integer.parseInt(value);
                    if (count > 0) {
                        howMany.put(role, count);
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }

        if (howMany.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please specify at least one role with positive count.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ShiftModel result = viewModel.addShift(date, shiftType, branch, howMany, duration);
        if (result != null) {
            JOptionPane.showMessageDialog(frame, "Shift added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            frame.dispose();
            new MenuScreenHR(hrId);
        } else {
            JOptionPane.showMessageDialog(frame, "Failed to add shift.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
