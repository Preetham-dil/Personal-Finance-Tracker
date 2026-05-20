import java.util.ArrayList;

public class FinanceManager {

    // Dynamic Storage
    ArrayList<Transaction> transactions =
            new ArrayList<>();

    // Add Transaction
    public void addTransaction(Transaction t) {

        // Apply transaction logic
        t.apply();

        // Store dynamically
        transactions.add(t);

        System.out.println(
                "Transaction Stored Successfully!"
        );
    }

    // Display Transactions
    public void showTransactions() {

        System.out.println(
                "\n===== Transaction History ====="
        );

        for (Transaction t : transactions) {

            System.out.println(
                    
                     " | Category: " + t.category
                    + " | Description: " + t.description
                    + " | Amount: ₹" + t.amount
                    + " | Date: " + t.date
            );
        }
    }

    // Total Transactions
    public int getTotalTransactions() {

        return transactions.size();
    }
}