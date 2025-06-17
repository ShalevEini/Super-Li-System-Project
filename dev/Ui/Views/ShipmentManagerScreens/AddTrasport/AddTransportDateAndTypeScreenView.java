package Ui.Views.ShipmentManagerScreens.AddTrasport;

import DomainLayer.Shift.ShiftBL;
import Ui.Views.ShipmentManagerScreens.MenuScreenShipmentManager;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class AddTransportDateAndTypeScreenView {
    private final JFrame frame;
    private JDateChooser dateChooser;
    private JComboBox<ShiftBL.shiftType> shiftTypeComboBox;
    private String id;
    public AddTransportDateAndTypeScreenView(String id) {
        this.id=id;
        frame = new JFrame("Add Transport - Date and Shift Type");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Date
        formPanel.add(new JLabel("Select Date:"));
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        formPanel.add(dateChooser);

        // Shift Type
        formPanel.add(new JLabel("Select Shift Type:"));
        shiftTypeComboBox = new JComboBox<>(ShiftBL.shiftType.values());
        formPanel.add(shiftTypeComboBox);

        // Buttons
        JButton submitButton = new JButton("Continue");
        JButton cancelButton = new JButton("Cancel");

        submitButton.addActionListener(e -> handleSubmit());
        cancelButton.addActionListener(e ->
        {
            frame.dispose();
            new MenuScreenShipmentManager(id);
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(cancelButton);
        buttonPanel.add(submitButton);

        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleSubmit() {
        Date date = dateChooser.getDate();
        ShiftBL.shiftType shiftType = (ShiftBL.shiftType) shiftTypeComboBox.getSelectedItem();

        if (date == null || shiftType == null) {
            JOptionPane.showMessageDialog(frame, "Please select both date and shift type.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }


        frame.dispose();
        new SelectBranchForTransportScreenView( date, shiftType,id);
        // example: new NextScreenView(date, shiftType);
    }
}
