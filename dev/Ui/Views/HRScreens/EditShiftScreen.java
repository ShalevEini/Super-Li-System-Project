package Ui.Views.HRScreens;

import DomainLayer.Shift.ShiftBL;
import PresentationLayer.WorkerMoudle.ShiftModel;
import PresentationLayer.WorkerMoudle.WorkerModel;
import Service.WorkerMoudle.Result;
import Ui.ViewModel.HRScreenViewModel.TryToAssignWorkerToShiftScreenViewModel;

import javax.swing.*;
import java.awt.*;
import java.util.Date;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.List;

public class EditShiftScreen {
    private JFrame frame;
    private TryToAssignWorkerToShiftScreenViewModel viewModel;
    private ShiftModel shiftModel;
    private JPanel assignedPanel;
    private JLabel messageLabel;
    private JPanel withInlayPanel;
    private JPanel withoutInlayPanel;

    public EditShiftScreen(Date date, ShiftBL.shiftType shiftType, String branch, String hrId) {
        this.viewModel = new TryToAssignWorkerToShiftScreenViewModel(date, shiftType, branch);
        this.shiftModel = viewModel.getShiftModel();
        if (shiftModel == null) {
            JOptionPane.showMessageDialog(null, "No such shift exists!", "Error", JOptionPane.ERROR_MESSAGE);
            new WhichShiftScreenView(hrId);
            return;
        }
        initializeUI(hrId);
    }

    private void initializeUI(String hrId) {
        frame = new JFrame("Edit Shift Assignments");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLayout(new BorderLayout());

        messageLabel = new JLabel(shiftModel.howMuchWorkerYouNeed(), SwingConstants.CENTER);
        messageLabel.setForeground(Color.BLUE);
        frame.add(messageLabel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        withInlayPanel = buildWorkerPanel(viewModel.getAllTheWorkerWhoSubmitInlay(), "Workers with Inlay");
        withoutInlayPanel = buildWorkerPanel(viewModel.getAllTheWorkerWhoNotSubmitInlay(), "Workers without Inlay");

        assignedPanel = new JPanel();
        assignedPanel.setLayout(new BoxLayout(assignedPanel, BoxLayout.Y_AXIS));
        assignedPanel.setBorder(BorderFactory.createTitledBorder("Assigned Workers"));

        mainPanel.add(withInlayPanel);
        mainPanel.add(withoutInlayPanel);
        mainPanel.add(new JScrollPane(assignedPanel));

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> handleBack(hrId));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // 💡 Load already assigned workers
        populateAssignedWorkers();

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel buildWorkerPanel(List<WorkerModel> workers, String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder(title));

        if (workers != null) {
            for (WorkerModel worker : workers) {
                JPanel workerPanel = new JPanel();
                workerPanel.setLayout(new BoxLayout(workerPanel, BoxLayout.Y_AXIS));
                workerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                workerPanel.add(new JLabel(worker.getName() + " (" + worker.getId() + ")"));

                for (var role : worker.getRoles()) {
                    JButton roleButton = new JButton(role.getRoleName());
                    roleButton.addActionListener(e -> handleAssignWorker(worker, role.getRoleName(), panel, workerPanel));
                    workerPanel.add(roleButton);
                }
                panel.add(workerPanel);
            }
        }

        return panel;
    }

    private void handleAssignWorker(WorkerModel worker, String role, JPanel parentPanel, JPanel workerPanel) {
        Result<Boolean> inlayResult = viewModel.didWorkerAddInlay(worker.getId());
        if (!Boolean.TRUE.equals(inlayResult.getData())) {
            int result = JOptionPane.showConfirmDialog(frame, "Worker did not submit inlay. Assign anyway?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (result != JOptionPane.YES_OPTION) return;
        }

        Result<WorkerModel> result = viewModel.tryToAssignWorkerToShift(worker.getId(), role);
        if (result != null && result.getData() != null) {
            parentPanel.remove(workerPanel);
            parentPanel.revalidate();
            parentPanel.repaint();

            JButton assignedButton = new JButton(worker.getName() + " assigned as " + role);
            assignedButton.addActionListener(ev -> handleRemoveWorker(worker.getId(), assignedButton));
            assignedPanel.add(assignedButton);
            assignedPanel.revalidate();
            assignedPanel.repaint();
        } else {
            JOptionPane.showMessageDialog(frame, result != null ? result.getErrorMessage() : "Unknown error.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleRemoveWorker(String workerId, JButton assignedButton) {
        int result = JOptionPane.showConfirmDialog(frame, "Remove worker from shift?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (result != JOptionPane.YES_OPTION) return;

        WorkerModel removed = viewModel.removeWorkerFromShift(workerId);
        if (removed != null) {
            assignedPanel.remove(assignedButton);
            assignedPanel.revalidate();
            assignedPanel.repaint();

            JPanel targetPanel = viewModel.didWorkerAddInlay(workerId).getData() ? withInlayPanel : withoutInlayPanel;

            JPanel workerPanel = new JPanel();
            workerPanel.setLayout(new BoxLayout(workerPanel, BoxLayout.Y_AXIS));
            workerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            workerPanel.add(new JLabel(removed.getName() + " (" + removed.getId() + ")"));

            for (var role : removed.getRoles()) {
                JButton roleButton = new JButton(role.getRoleName());
                roleButton.addActionListener(e -> handleAssignWorker(removed, role.getRoleName(), targetPanel, workerPanel));
                workerPanel.add(roleButton);
            }

            targetPanel.add(workerPanel);
            targetPanel.revalidate();
            targetPanel.repaint();
        } else {
            JOptionPane.showMessageDialog(frame, "Failed to remove worker from shift.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateAssignedWorkers() {
        Dictionary<String, List<String>> assigned = shiftModel.getWorkers(); // Role -> List of Worker IDs
        if (assigned == null) return;

        for (Enumeration<String> e = assigned.keys(); e.hasMoreElements(); ) {
            String role = e.nextElement();
            List<String> workerIds = assigned.get(role);
            if (workerIds == null) continue;

            for (String workerId : workerIds) {

                JButton assignedButton = new JButton(workerId + " assigned as " + role);
                assignedButton.addActionListener(ev -> handleRemoveWorker(workerId, assignedButton));
                assignedPanel.add(assignedButton);
            }
        }

        assignedPanel.revalidate();
        assignedPanel.repaint();
    }


    private void handleBack(String hrId) {
        frame.dispose();
        new MenuScreenHR(hrId);
    }
}
