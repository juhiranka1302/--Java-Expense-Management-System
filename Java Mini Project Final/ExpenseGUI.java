import javax.swing.*;
import java.awt.*;

public class ExpenseGUI {
    public static void main(String[] args) {

        ExpenseManager obj = new ExpenseManager();

        JFrame f = new JFrame("Expense Manager");
        f.setSize(500, 550);
        f.setLayout(new BorderLayout());

        // TOP PANEL (inputs)
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField amount = new JTextField();
        JTextField category = new JTextField();
        JTextField date = new JTextField();
        JTextField payment = new JTextField();

        inputPanel.add(new JLabel("Amount"));
        inputPanel.add(amount);

        inputPanel.add(new JLabel("Category"));
        inputPanel.add(category);

        inputPanel.add(new JLabel("Date (dd-MM-yyyy)"));
        inputPanel.add(date);

        inputPanel.add(new JLabel("Payment (cash/upi/bank)"));
        inputPanel.add(payment);

        // CENTER (output)
        JTextArea area = new JTextArea();
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(area);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        JButton add = new JButton("Add");
        JButton view = new JButton("View");
        JButton total = new JButton("Total");
        JButton delete = new JButton("Delete");
        JButton categoryBtn = new JButton("Category");
        JButton paymentBtn = new JButton("Payment");
        JButton monthBtn = new JButton("Monthly");
        JButton highestBtn = new JButton("Highest");

        buttonPanel.add(add);
        buttonPanel.add(view);
        buttonPanel.add(total);
        buttonPanel.add(delete);
        buttonPanel.add(categoryBtn);
        buttonPanel.add(paymentBtn);
        buttonPanel.add(monthBtn);
        buttonPanel.add(highestBtn);

        // ADD PANELS TO FRAME
        f.add(inputPanel, BorderLayout.NORTH);
        f.add(scroll, BorderLayout.CENTER);
        f.add(buttonPanel, BorderLayout.SOUTH);

        // ================= ACTIONS =================

        add.addActionListener(e -> {
            try {
                obj.addExpense(
                        Double.parseDouble(amount.getText()),
                        category.getText(),
                        date.getText(),
                        payment.getText()
                );
                JOptionPane.showMessageDialog(f, "Added Successfully");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Invalid Input");
            }
        });

        view.addActionListener(e -> {
            area.setText("No  Amount   Category   Date         Payment\n");
            area.append("-------------------------------------------\n");

            int i = 1;
            for (Expense ex : obj.list) {
                area.append(String.format("%-3d %-8.2f %-10s %-12s %-10s\n",
                        i++, ex.amount, ex.category, ex.date, ex.paymentMethod));
            }
        });

        total.addActionListener(e -> {
            double sum = 0;
            for (Expense ex : obj.list) sum += ex.amount;
            JOptionPane.showMessageDialog(f, "Total = " + sum);
        });

        delete.addActionListener(e -> {
            try {
                int i = Integer.parseInt(JOptionPane.showInputDialog("Enter index:"));
                obj.deleteExpense(i);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Invalid index");
            }
        });

        categoryBtn.addActionListener(e -> obj.categoryWiseTotal());
        paymentBtn.addActionListener(e -> obj.paymentSummary());

        monthBtn.addActionListener(e -> {
            String m = JOptionPane.showInputDialog("Enter MM-yyyy:");
            obj.monthlyFilter(m);
        });

        highestBtn.addActionListener(e -> obj.highestExpense());

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}