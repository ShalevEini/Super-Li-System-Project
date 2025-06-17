package Ui.Views.HRScreens;

import PresentationLayer.WorkerMoudle.BranchModel;
import PresentationLayer.WorkerMoudle.RoleModel;
import PresentationLayer.WorkerMoudle.ShiftModel;
import Ui.ViewModel.HRScreenViewModel.ViewDetailsScreensViewModel;
import Ui.Views.StoreManager.StoreManagerScreenMenu;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ViewAllTheDetailView {
    private final JFrame frame;
    private final ViewDetailsScreensViewModel viewModel;

    public ViewAllTheDetailView(String hrId, int option,int type) {
        viewModel = new ViewDetailsScreensViewModel();

        frame = new JFrame("View Details");
        frame.setSize(900, 650);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        displayArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("📋 Results"));

        JButton backButton = new JButton("🔙 Back to Menu");
        backButton.addActionListener(e -> {
            frame.dispose();
            if(type==1){
                new MenuScreenHR(hrId);
            }else {
                new StoreManagerScreenMenu("1");
            }
        });

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(backButton, BorderLayout.SOUTH);

        switch (option) {
            case 1 -> displayArea.setText(loadAllShiftsBeautifully());
            case 2 -> displayArea.setText(loadAllBranchesBeautifully());
            case 3 -> displayArea.setText(loadAllRolesBeautifully());
            default -> displayArea.setText("❌ Invalid option. Please enter 1 (shifts), 2 (branches), or 3 (roles).");
        }

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private String loadAllShiftsBeautifully() {
        StringBuilder sb = new StringBuilder();
        Map<BranchModel, List<ShiftModel>> allShifts = viewModel.getAllShifts();
        if (allShifts == null || allShifts.isEmpty()) {
            return "❌ No shifts available.";
        }

        sb.append("🗂️ All Shifts Grouped by Branch\n");
        sb.append("============================================\n\n");

        for (Map.Entry<BranchModel, List<ShiftModel>> entry : allShifts.entrySet()) {
            BranchModel branch = entry.getKey();
            sb.append("🏬 Branch: ").append(branch.getBranchName()).append("\n");
            sb.append("────────────────────────────────────────────\n");
            for (ShiftModel shift : entry.getValue()) {
                sb.append(String.format("📅 Date       : %s\n", new java.text.SimpleDateFormat("dd/MM/yyyy").format(shift.getDate())));
                sb.append(String.format("🕒 Shift Type : %s\n", shift.getWhichShift()));
                sb.append(String.format("⏳ Duration   : %.1f hours\n", shift.getTime()));

                sb.append("👥 Required Workers:\n");
                shift.getHowMuchWorkerYouNeed().keys().asIterator().forEachRemaining(role ->
                        sb.append("   - ").append(role)
                                .append(": ").append(shift.getHowMuchWorkerYouNeed().get(role)).append("\n")
                );

                sb.append("✅ Assigned Workers:\n");
                shift.getWorkers().keys().asIterator().forEachRemaining(role ->
                        sb.append("   - ").append(role)
                                .append(": ").append(String.join(", ", shift.getWorkers().get(role))).append("\n")
                );

                sb.append("────────────────────────────────────────────\n\n");
            }
        }

        return sb.toString();
    }

    private String loadAllBranchesBeautifully() {
        StringBuilder sb = new StringBuilder();
        List<BranchModel> branches = viewModel.getAllBranches();
        if (branches == null || branches.isEmpty()) {
            return "❌ No branches available.";
        }

        sb.append("🏬 All Branches\n");
        sb.append("===============\n\n");

        for (int i = 0; i < branches.size(); i++) {
            BranchModel b = branches.get(i);
            sb.append(String.format("%2d. %s\n", i + 1, b.getBranchName()));
        }

        return sb.toString();
    }

    private String loadAllRolesBeautifully() {
        StringBuilder sb = new StringBuilder();
        List<RoleModel> roles = viewModel.getAllRoles();
        if (roles == null || roles.isEmpty()) {
            return "❌ No roles available.";
        }

        sb.append("👷 All Roles in System\n");
        sb.append("======================\n\n");

        for (int i = 0; i < roles.size(); i++) {
            RoleModel r = roles.get(i);
            sb.append(String.format("%2d. %s\n", i + 1, r.getRoleName()));
        }

        return sb.toString();
    }
}
