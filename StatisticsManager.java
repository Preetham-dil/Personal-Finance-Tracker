public class StatisticsManager {

    // Total Income
    public double calculateIncome(
            FinanceManager manager) {

        double totalIncome = 0;

        for (Transaction t :
                manager.transactions) {

            if (t instanceof Income) {

                totalIncome =
                        totalIncome + t.amount;
            }
        }

        return totalIncome;
    }

    // Total Expense
    public double calculateExpense(
            FinanceManager manager) {

        double totalExpense = 0;

        for (Transaction t :
                manager.transactions) {

            if (t instanceof Expense) {

                totalExpense =
                        totalExpense + t.amount;
            }
        }

        return totalExpense;
    }

    // Savings
    public double calculateSavings(
            FinanceManager manager) {

        double income =
                calculateIncome(manager);

        double expense =
                calculateExpense(manager);

        return income - expense;
    }

    // Display Statistics
    public void showStatistics(
            FinanceManager manager) {

        System.out.println(
                "\n===== Statistics ====="
        );

        System.out.println(
                "Total Income: Rs"
                + calculateIncome(manager)
        );

        System.out.println(
                "Total Expense: Rs"
                + calculateExpense(manager)
        );

        System.out.println(
                "Savings: Rs"
                + calculateSavings(manager)
        );

        System.out.println(
                "Current Balance: Rs"
                + Transaction.balance
        );
    }
}