public class Transaction {
    // Fields
    private String type;    // e.g., "Deposit" or "Withdrawal"
    private double amount;
    private String date;    // e.g., "2025-08-25"

    // Constructor
    public Transaction(String type, double amount, String date) {
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    // Getter and Setter for type
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Getter and Setter for amount
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    // Getter and Setter for date
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    // Optional: Display transaction info
    @Override
    public String toString() {
        return "Transaction{type='" + type + "', amount=" + amount + ", date='" + date + "'}";
    }
}
