import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BudgetGUI {
    private BudgetManager manager;
    private JFrame frame;
    private JTextField incomeNameField, incomeAmountField, expenseNameField, expenseAmountField;
    private JLabel incomeLabel, expenseLabel, balanceLabel;
    private JTextArea transactionArea;

    public BudgetGUI() {
        manager = new BudgetManager();

        frame = new JFrame("Monthly Budget Manager");
        frame.setSize(450, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        frame.add(new JLabel("Income Name:"));
        incomeNameField = new JTextField(10);
        frame.add(incomeNameField);

        frame.add(new JLabel("Amount:"));
        incomeAmountField = new JTextField(7);
        frame.add(incomeAmountField);

        JButton addIncomeBtn = new JButton("Add Income");
        frame.add(addIncomeBtn);

        frame.add(new JLabel("Expense Name:"));
        expenseNameField = new JTextField(10);
        frame.add(expenseNameField);

        frame.add(new JLabel("Amount:"));
        expenseAmountField = new JTextField(7);
        frame.add(expenseAmountField);

        JButton addExpenseBtn = new JButton("Add Expense");
        frame.add(addExpenseBtn);

        incomeLabel = new JLabel("Total Income: ₹0");
        expenseLabel = new JLabel("Total Expense: ₹0");
        balanceLabel = new JLabel("Balance: ₹0");

        frame.add(incomeLabel);
        frame.add(expenseLabel);
        frame.add(balanceLabel);

        transactionArea = new JTextArea(12, 35);
        transactionArea.setEditable(false);
        frame.add(new JScrollPane(transactionArea));

        JButton showTransactionsBtn = new JButton("Show All Transactions");
        frame.add(showTransactionsBtn);

        addIncomeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = incomeNameField.getText();
                    double amount = Double.parseDouble(incomeAmountField.getText());
                    manager.addIncome(name, amount);
                    updateSummary();
                    incomeNameField.setText("");
                    incomeAmountField.setText("");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid income details!");
                }
            }
        });

        addExpenseBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = expenseNameField.getText();
                    double amount = Double.parseDouble(expenseAmountField.getText());
                    manager.addExpense(name, amount);
                    updateSummary();
                    expenseNameField.setText("");
                    expenseAmountField.setText("");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid expense details!");
                }
            }
        });

        showTransactionsBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showTransactions();
            }
        });

        frame.setVisible(true);
    }

    private void updateSummary() {
        incomeLabel.setText("Total Income: ₹" + manager.getTotalIncome());
        expenseLabel.setText("Total Expense: ₹" + manager.getTotalExpense());
        balanceLabel.setText("Balance: ₹" + manager.getBalance());
    }

    private void showTransactions() {
        transactionArea.setText("");
        for (Transaction t : manager.getTransactions()) {
            transactionArea.append(t.toString() + "\n");
        }
    }

    public static void main(String[] args) {
        new BudgetGUI();
    }
}
