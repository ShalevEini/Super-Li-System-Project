package Ui.Views.WorkersScreens;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.Screens.DriverScreen;
import PresentationLayer.WorkerMoudle.WorkerModel;

import javax.swing.*;

import Ui.ViewModel.WorkerPakcage.WorkerViewModel;
import Ui.Views.Driver.DriverScreenView;
import Ui.Views.ShiftManager.ShiftManagerScreenView;
import Ui.Views.ShiftManagerDriver.DriverShiftManager;
import Ui.Views.Worker.WorkerScreen;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Date;

public class AddInlayScreenView {
    private final JFrame frame;
    private final String workerId;
    private final WorkerViewModel viewModel;
    private String type;
    public AddInlayScreenView(String workerId,String type) {
        this.workerId = workerId;
        this.viewModel = new WorkerViewModel();
        frame = new JFrame("Add Inlay");
        this.type=type;
        buildUI();
    }

    private void buildUI() {
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Date chooser
        JLabel dateLabel = new JLabel("Choose date:");
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");

        // Shift type chooser
        JLabel shiftLabel = new JLabel("Choose shift type:");
        JComboBox<ShiftBL.shiftType> shiftTypeBox = new JComboBox<>(ShiftBL.shiftType.values());

        // Buttons panel
        JButton addButton = new JButton("Add Inlay");
        JButton backButton = new JButton("Back");

        JLabel resultLabel = new JLabel("", SwingConstants.CENTER);
        resultLabel.setForeground(Color.RED);

        addButton.addActionListener((ActionEvent e) -> {
            Date date = dateChooser.getDate();
            ShiftBL.shiftType shift = (ShiftBL.shiftType) shiftTypeBox.getSelectedItem();

            if (date == null || shift == null) {
                resultLabel.setText("Please select both date and shift type.");
                return;
            }

            WorkerModel success = viewModel.AddInlay(date, shift,workerId);
            if (success!=null) {
                JOptionPane.showMessageDialog(frame, "Inlay added successfully!");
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
            } else {
                resultLabel.setText("Failed to add inlay. Maybe already added?");
            }
        });

        backButton.addActionListener((ActionEvent e) -> {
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

        // Layout setup
        mainPanel.add(dateLabel);
        mainPanel.add(dateChooser);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(shiftLabel);
        mainPanel.add(shiftTypeBox);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(addButton);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(backButton);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(resultLabel);

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
