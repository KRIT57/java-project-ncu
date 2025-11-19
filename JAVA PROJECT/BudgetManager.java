import java.util.ArrayList;

public class BudgetManager {
    private ArrayList<Transaction> transactions;

    public BudgetManager() {
        transactions = new ArrayList<>();
    }

    public void addIncome(String name, double amount) {
        transactions.add(new Transaction(name, amount, true));
    }

    public void addExpense(String name, double amount) {
        transactions.add(new Transaction(name, amount, false));
    }

    public double getTotalIncome() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.isIncome()) total += t.getAmount();
        }
        return total;
    }

    public double getTotalExpense() {
        double total = 0;
        for (Transaction t : transactions) {
            if (!t.isIncome()) total += t.getAmount();
        }
        return total;
    }

    public double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
}
