package Ui.Views.Inventory;

import General.GlobalContext;
import Ui.Views.Inventory.CateogryManagerView.*;
import Ui.Views.Inventory.ItemInventory.*;
import Ui.Views.LoginScreen;
import Ui.Views.Supplier.ItemManager.AddDiscountItemView;
import Ui.Views.Supplier.ItemManager.AddItemView;
import Ui.Views.Supplier.ItemManager.RemoveItem;
import Ui.Views.Supplier.ItemManager.showItemView;
import Ui.Views.Supplier.OrderManager.AddItemToOrder;
import Ui.Views.Supplier.OrderManager.CreateOrderScreenView;
import Ui.Views.Supplier.OrderManager.MakeOrderAsDelivered;
import Ui.Views.Supplier.OrderManager.ShowOrderView;
import Ui.Views.Supplier.SupplierManager.*;

import javax.swing.*;
import java.awt.*;

public class InventoryMenu {
    private final JFrame frame;
    public InventoryMenu() {
        this.frame = new JFrame("Worker Menu");
        buildUI();
    }
    private void buildUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 400);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Worker Menu", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(titleLabel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        String[] actions;
        System.out.println("1. Generate Shortage Report");
        System.out.println("2. Generate Category Report");
        System.out.println("3. Generate Defective Items Report");
        if (GlobalContext.isLogin) {
            actions = new String[]{
                    "1. Add Category",
                    "2. Add Subcategory",
                    "3. Set Category Discount",
                    "4. View Category",
                    "5. Add Item to Category",
                    "6. Add Item",
                    "7. View Item",
                    "8. Set Item Discount",
                    "9. Add Stock to Warehouse",
                    "10. Move Items to Shelf",
                    "11. Remove Items from Shelf",
                    "12. Report Defective Items",
                    "13. Check Stock Levels",
                    "14. Generate Shortage Report",
                    "15. Generate Category Report",
                    "16. Generate Defective Items Report",
                    "17. Show All The Items",
                    "18. Show All The Categories",
                    "19. Show All The Defected items",
                    "20. logout"
            };
        } else {
            actions = new String[]{
                    "1. Add Category",
                    "2. Add Subcategory",
                    "3. Set Category Discount",
                    "4. View Category",
                    "5. Add Item to Category",
                    "6. Add Item",
                    "7. View Item",
                    "8. Set Item Discount",
                    "9. Add Stock to Warehouse",
                    "10. Move Items to Shelf",
                    "11. Remove Items from Shelf",
                    "12. Report Defective Items",
                    "13. Check Stock Levels",
                    "14. Generate Shortage Report",
                    "15. Generate Category Report",
                    "16. Generate Defective Items Report",
                    "17. Show All The Items",
                    "18. Show All The Categories",
                    "19. Show All The Defected items",
            };
        }



        for (int i = 0; i < actions.length; i++) {
            menuPanel.add(createCard(i + 1, actions[i]));
            menuPanel.add(Box.createVerticalStrut(10));
        }

        JScrollPane scrollPane = new JScrollPane(menuPanel);
        scrollPane.setBorder(null);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel createCard(int number, String text) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(400, 50));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel icon = new JLabel(UIManager.getIcon("OptionPane.informationIcon"));
        icon.setPreferredSize(new Dimension(40, 40));
        card.add(icon, BorderLayout.WEST);

        JLabel label = new JLabel(number + ". " + text);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        card.add(label, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                handleAction(number);
            }
        });

        return card;
    }
    private void handleAction(int actionNumber) {
        frame.dispose();
        switch (actionNumber) {
            case 1:
                new AddCategoryScreenView().setVisible(true);
                break;
            case 2:
                new AddSubCategory().setVisible(true);
                break;
            case 3:
                new SetCategoryDiscountScreenView().setVisible(true);
                break;
            case 4:
                new ViewCategory().setVisible(true);
                break;
            case 5:
                new AddItemToCategoryScreenView().setVisible(true);
                break;
            case 6:
                new AddItemScreen().setVisible(true);
                break;
            case 7:
                new ShowItemScreenInventory();
                break;
            case 8:
                new setDiscountItemScreenView();

                break;
            case 9:
                new AddStockToItemScreenView("addStock");

                break;
            case 10:
                new AddStockToItemScreenView("moveToShelf");

                break;
            case 11:
                new AddStockToItemScreenView("removeFromShelf");

                break;
            case 12:
                new ReportDefectedItemScreenView();

                break;
            case 13:
                new showStock();

                break;
            case 14:
                new ShowReportScreenView("ShortageReport");

                break;
            case 15:
                new ShowReportScreenView("CategoryReport");

                break;
            case 16:
                new ShowReportScreenView("DefectReport");

                break;
            case 17:
                new ShowDataScreen("items",1);

                break;
            case 18:
                new ShowDataScreen("categories",1);

                break;
            case 19:
                new ShowDataScreen("defects",1);

                break;
            case 20:
                if(GlobalContext.isLogin) {
                    new LoginScreen();
                }
                break;

            default:
                JOptionPane.showMessageDialog(null, "Invalid action", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
