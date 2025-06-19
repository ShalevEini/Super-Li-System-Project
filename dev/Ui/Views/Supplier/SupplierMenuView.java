package Ui.Views.Supplier;

import General.GlobalContext;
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

public class SupplierMenuView {
    private final JFrame frame;
    public SupplierMenuView() {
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
        if (GlobalContext.isLogin) {
            actions = new String[]{
                    "1. Add Supplier",
                    "2. View Supplier",
                    "3. Add Agreement",
                    "4. Add Item To Agreement",
                    "5. Show Agreement",
                    "6.Add item",
                    "7. Show Item",
                    "8. Add Item Discount",
                    "9. Create Order",
                    "10. Add item to Order",
                    "11. Show Order",
                    "12 Make order As Delivered",
                    "13 show supplier",
                    "14 show all the orders",
                    "15 show all the items",
                    "16. logout"
            };
        } else {
            actions = new String[]{
                    "1. Add Supplier",
                    "2. View Supplier",
                    "3. Add Agreement",
                    "4. Add Item To Agreement",
                    "5. Show Agreement",
                    "6.Add item",
                    "7. Show Item",
                    "8. Add Item Discount",
                    "9. Create Order",
                    "10. Add item to Order",
                    "11. Show Order",
                    "12 Make order As Delivered",
                    "13 show supplier",
                    "14 show all the orders",
                    "15 show all the items",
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
                new AddSupplierScreen();
                break;
            case 2:
                new ViewSupplierView(0);
                break;
            case 3:
                new AddAgreementsView();
                break;
            case 4:
                new AddItemToAgreementView();
                break;
            case 5:
                new ViewSupplierView(1);
                break;
            case 6:
                new AddItemView();
                break;
            case 7:
                new showItemView();
                break;
            case 8:
                new AddDiscountItemView();

                break;
            case 9:
                new CreateOrderScreenView();

                break;
            case 10:
                new AddItemToOrder();

                break;
            case 11:
                new ShowOrderView();

                break;
            case 12:
                new MakeOrderAsDelivered();

                break;
            case 13:
                new ShowDataScreen("supplier",0);

                break;
            case 14:
                new ShowDataScreen("order",0);
                break;
            case 15:
                new ShowDataScreen("item",0);
                break;
            case 16:
                if(GlobalContext.isLogin) {
                    new LoginScreen();
                }
                break;

            default:
                JOptionPane.showMessageDialog(null, "Invalid action", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
