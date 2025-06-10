package Ui.Views.WorkersScreens;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.ShiftModel;
import Ui.ViewModel.WorkerPakcage.WorkerViewModel;
import Ui.Views.Driver.DriverScreenView;
import Ui.Views.ShiftManager.ShiftManagerScreenView;
import Ui.Views.ShiftManagerDriver.DriverShiftManager;
import Ui.Views.Worker.WorkerScreen;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Date;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.List;

public class ViewMyShift {
    private final JFrame frame;
    private final String workerId;
    private final WorkerViewModel viewModel;
    private String type;

    public ViewMyShift(String workerId,String type) {
        this.workerId = workerId;
        this.type = type;
        this.viewModel = new WorkerViewModel();
        frame = new JFrame("View My Shift");
        buildUI();
    }

    private void buildUI() {
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel dateLabel = new JLabel("Select Date:");
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");

        JLabel shiftTypeLabel = new JLabel("Select Shift Type:");
        JComboBox<ShiftBL.shiftType> shiftTypeComboBox = new JComboBox<>(ShiftBL.shiftType.values());

        JTextArea resultArea = new JTextArea(10, 40); // 10 שורות, 40 תווים לרוחב
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setPreferredSize(new Dimension(450, 200)); // ג

        JButton viewButton = new JButton("View Shift");
        JButton backButton = new JButton("Back");

        viewButton.addActionListener((ActionEvent e) -> {
            Date date = dateChooser.getDate();
            ShiftBL.shiftType shiftType = (ShiftBL.shiftType) shiftTypeComboBox.getSelectedItem();

            if (date == null || shiftType == null) {
                resultArea.setText("Please select a date and shift type.");
                return;
            }

            ShiftModel shift = viewModel.ViewShift(workerId, date, shiftType);
            if (shift == null) {
                resultArea.setText("No shift found.");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("Date: ").append(shift.getDate()).append("\n");
                sb.append("Shift Type: ").append(shift.getWhichShift()).append("\n");
                sb.append("Branch: ").append(shift.getBranch().getBranchName()).append("\n");
                sb.append("Duration: ").append(shift.getTime()).append(" hours\n");
                sb.append("Assigned Workers:\n");

                Dictionary<String, List<String>> workersByRole = shift.getWorkers();
                Enumeration<String> roles = workersByRole.keys();
                while (roles.hasMoreElements()) {
                    String role = roles.nextElement();
                    List<String> workers = workersByRole.get(role);
                    for (String worker : workers) {
                        sb.append("  ").append(role).append(" - ").append(worker).append("\n");
                    }
                }

                resultArea.setText(sb.toString());
            }
        });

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

        mainPanel.add(dateLabel);
        mainPanel.add(dateChooser);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(shiftTypeLabel);
        mainPanel.add(shiftTypeComboBox);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(viewButton);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(backButton);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(scrollPane);

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
