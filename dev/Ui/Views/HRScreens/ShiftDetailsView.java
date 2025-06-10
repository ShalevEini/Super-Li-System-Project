package Ui.Views.HRScreens;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.ShiftModel;
import Ui.ViewModel.HRScreenViewModel.ViewDetailsScreensViewModel;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;

public class ShiftDetailsView {
    private final JFrame frame;
    private final ViewDetailsScreensViewModel viewModel;
    private final JComboBox<String> branchBox;
    private final JComboBox<ShiftBL.shiftType> shiftTypeBox;
    private final JDateChooser dateChooser;

    private final JTextArea shiftInfoArea;

    public ShiftDetailsView(String hrId) {
        viewModel = new ViewDetailsScreensViewModel();
        frame = new JFrame("Shift Details Viewer");
        frame.setSize(700, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // Top panel for inputs
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Select Shift"));

        inputPanel.add(new JLabel("Branch:"));
        branchBox = new JComboBox<>();
        viewModel.getAllBranches().forEach(branch -> branchBox.addItem(branch.getBranchName()));
        inputPanel.add(branchBox);

        inputPanel.add(new JLabel("Date:"));
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        inputPanel.add(dateChooser);

        inputPanel.add(new JLabel("Shift Type:"));
        shiftTypeBox = new JComboBox<>(ShiftBL.shiftType.values());
        inputPanel.add(shiftTypeBox);

        JButton viewButton = new JButton("View Shift");
        JButton backButton = new JButton("Back");

        inputPanel.add(backButton);
        inputPanel.add(viewButton);

        // Center panel for shift info display
        shiftInfoArea = new JTextArea();
        shiftInfoArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        shiftInfoArea.setEditable(false);
        shiftInfoArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(shiftInfoArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Shift Details"));

        // Event listeners
        viewButton.addActionListener(e -> handleViewShift());
        backButton.addActionListener(e -> {
            frame.dispose();
            new MenuScreenHR(hrId);
        });

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleViewShift() {
        String branch = (String) branchBox.getSelectedItem();
        Date date = dateChooser.getDate();
        ShiftBL.shiftType shiftType = (ShiftBL.shiftType) shiftTypeBox.getSelectedItem();

        if (branch == null || date == null || shiftType == null) {
            shiftInfoArea.setText("❗ Please select all fields (Branch, Date, Shift Type).");
            return;
        }

        ShiftModel shift = viewModel.ViewShiftHR(date, shiftType, branch);
        if (shift == null) {
            shiftInfoArea.setText("❌ No shift found for the selected criteria.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append(shift.toString()).append("\n");
        sb.append(shift.howMuchWorkerYouNeed());

        shiftInfoArea.setText(sb.toString());
    }

}
