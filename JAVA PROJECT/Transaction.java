import java.time.LocalDate;

public class Transaction {
    private String name;
    private double amount;
    private boolean isIncome;
    private LocalDate date; 

    public Transaction(String name, double amount, boolean isIncome) {
        this.name = name;
        this.amount = amount;
        this.isIncome = isIncome;
        this.date = LocalDate.now();  
    }

    public double getAmount() {
        return amount;
    }

    public String getName() {
        return name;
    }

    public boolean isIncome() {
        return isIncome;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        String type = isIncome ? "Income" : "Expense";
        return type + ": " + name + " - ₹" + amount + " (Date: " + date + ")";
    }
}
