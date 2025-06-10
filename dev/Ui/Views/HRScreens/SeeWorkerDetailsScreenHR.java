package Ui.Views.HRScreens;

import PresentationLayer.WorkerMoudle.WorkerModel;
import Ui.Views.StoreManager.StoreManagerScreenMenu;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SeeWorkerDetailsScreenHR {
    private final JFrame frame;
    private int type;

    public SeeWorkerDetailsScreenHR(List<WorkerModel> workers, String hrId,int type) {
        this.frame = new JFrame("All Worker Details");
        this.type=type;
        buildUI(workers, hrId);
    }

    private void buildUI(List<WorkerModel> workers, String hrId) {
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        JLabel header = new JLabel("All Worker Details", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(header, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        if (workers != null && !workers.isEmpty()) {
            for (WorkerModel w : workers) {
                contentPanel.add(createWorkerCard(w));
                contentPanel.add(Box.createRigidArea(new Dimension(0, 15))); // space between cards
            }
        } else {
            JLabel noWorkers = new JLabel("No worker details available.");
            noWorkers.setFont(new Font("Arial", Font.ITALIC, 14));
            contentPanel.add(noWorkers);
        }

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            if(type==1){
                new MenuScreenHR(hrId); // reopen menu
            }
            else {
                new StoreManagerScreenMenu("1");
            }
        });
        bottomPanel.add(backButton);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel createWorkerCard(WorkerModel worker) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        card.setBackground(Color.WHITE);

        JPanel info = new JPanel(new GridLayout(0, 2, 5, 5));
        info.add(new JLabel("ID:")); info.add(new JLabel(worker.getId()));
        info.add(new JLabel("Name:")); info.add(new JLabel(worker.getName()));
        info.add(new JLabel("Branch:")); info.add(new JLabel(worker.getBranch().getBranchName()));
        info.add(new JLabel("Salary:")); info.add(new JLabel(String.format("%.2f", worker.getSalary())));
        info.add(new JLabel("Employment Terms:")); info.add(new JLabel(worker.getTermsOfEmployment()));
        info.add(new JLabel("Deal Start Date:")); info.add(new JLabel(worker.getDealStartDate().toString()));

        // Roles
        JPanel rolesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rolesPanel.add(new JLabel("Roles:"));
        if (worker.getRoles() != null && !worker.getRoles().isEmpty()) {
            for (var role : worker.getRoles()) {
                rolesPanel.add(new JLabel("• " + role.getRoleName()));
            }
        } else {
            rolesPanel.add(new JLabel("None"));
        }

        // Licenses – only if not empty
        JPanel licensesPanel = null;
        if (worker.licenseTypes != null && !worker.licenseTypes.isEmpty()) {
            licensesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            licensesPanel.add(new JLabel("Licenses:"));
            for (var license : worker.licenseTypes) {
                licensesPanel.add(new JLabel("• " + license.toString()));
            }
        }

        JPanel bottom = new JPanel();
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
        bottom.add(rolesPanel);
        if (licensesPanel != null) {
            bottom.add(licensesPanel);
        }

        card.add(info, BorderLayout.CENTER);
        card.add(bottom, BorderLayout.SOUTH);

        return card;
    }

}
