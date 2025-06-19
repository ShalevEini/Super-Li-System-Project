package Ui.Views.Inventory.ItemInventory;

import Ui.ViewModel.ReportsViewModel.ReportsViewModel;
import PresentationLayer.Inventory.CategoryPL;
import PresentationLayer.Inventory.Report;
import PresentationLayer.Inventory.DefectReport;
import Ui.Views.Inventory.InventoryMenu;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ShowReportScreenView extends JFrame {
    private final ReportsViewModel viewModel;

    public ShowReportScreenView(String input) {
        this.viewModel = new ReportsViewModel();
        setTitle("Generated Report: " + input);
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Output area
        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with "Back" button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            dispose();
            new InventoryMenu();
        });
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Category Report logic
        if (input.equals("CategoryReport")) {
            JPanel topPanel = new JPanel(new BorderLayout(10, 10));
            topPanel.setBorder(BorderFactory.createTitledBorder("Select Categories"));

            List<CategoryPL> categories = viewModel.getAllCateogory();
            DefaultListModel<String> listModel = new DefaultListModel<>();
            for (CategoryPL cat : categories) {
                listModel.addElement(cat.getName());
            }

            JList<String> categoryList = new JList<>(listModel);
            categoryList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            JScrollPane listScroll = new JScrollPane(categoryList);
            listScroll.setPreferredSize(new Dimension(300, 120));
            topPanel.add(listScroll, BorderLayout.CENTER);

            JButton generateButton = new JButton("Generate Report");
            generateButton.addActionListener(e -> {
                List<String> selected = categoryList.getSelectedValuesList();
                if (selected.isEmpty()) {
                    outputArea.setText("⚠️ Please select at least one category.");
                } else {
                    try {
                        String[] selectedCategories = selected.toArray(new String[0]);
                        Report categoryReport = viewModel.generateCategoryReport(selectedCategories);
                        outputArea.setText(categoryReport.toString());
                    } catch (Exception ex) {
                        outputArea.setText("❌ Error generating category report:\n" + ex.getMessage());
                    }
                }
            });

            topPanel.add(generateButton, BorderLayout.SOUTH);
            add(topPanel, BorderLayout.NORTH);
        }

        // Defect Report logic
        else if (input.equals("DefectReport")) {
            JPanel topPanel = new JPanel(new GridLayout(3, 2, 10, 10));
            topPanel.setBorder(BorderFactory.createTitledBorder("Select Date Range"));

            topPanel.add(new JLabel("Start Date:"));
            JDateChooser startDateChooser = new JDateChooser();
            topPanel.add(startDateChooser);

            topPanel.add(new JLabel("End Date:"));
            JDateChooser endDateChooser = new JDateChooser();
            topPanel.add(endDateChooser);

            JButton generateButton = new JButton("Generate Report");
            generateButton.addActionListener(e -> {
                try {
                    Date startDate = startDateChooser.getDate();
                    Date endDate = endDateChooser.getDate();

                    if (startDate == null || endDate == null) {
                        outputArea.setText("⚠️ Please select both start and end dates.");
                        return;
                    }

                    DefectReport defectReport = viewModel.generateDefectReport(startDate, endDate);
                    outputArea.setText(defectReport.toString());

                } catch (Exception ex) {
                    outputArea.setText("❌ Error generating defect report:\n" + ex.getMessage());
                }
            });

            topPanel.add(generateButton);
            add(topPanel, BorderLayout.NORTH);
        }


        // Shortage Report – immediately generated
        else if (input.equals("ShortageReport")) {
            try {
                Report shortage = viewModel.generateShortageReport();
                outputArea.setText(shortage.toString());
            } catch (Exception ex) {
                outputArea.setText("❌ Error generating shortage report:\n" + ex.getMessage());
            }
        }

        // Unknown input
        else {
            outputArea.setText("❌ Unknown report type: " + input);
        }

        setVisible(true);
    }
}
