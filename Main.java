import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        DatabaseConnection.getConnection();

        Scanner sc = new Scanner(System.in);

        FinanceManager manager =
                new FinanceManager();

        TransactionDAO dao =
                new TransactionDAO();

        StatisticsManager stats =
                new StatisticsManager();

        int choice;

        do {

            System.out.println(
                    "\n===== Personal Finance Tracker ====="
            );

            System.out.println("1. Add Income");

            System.out.println("2. Add Expense");

            System.out.println("3. Show Balance");

            System.out.println("4. Transaction History");

            System.out.println("5. Show Statistics");

            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    

                    System.out.print(
                            "Enter Category: "
                    );

                    String incomeCategory =
                            sc.nextLine();

                    System.out.print(
                            "Enter Description: "
                    );

                    String incomeDesc =
                            sc.nextLine();

                    System.out.print(
                            "Enter Amount: "
                    );

                    double incomeAmount =
                            sc.nextDouble();

                    sc.nextLine();

                    System.out.print(
                            "Enter Date: "
                    );

                    String incomeDate =
                            sc.nextLine();

                    Transaction income =
                            new Income(
                                    
                                    incomeCategory,
                                    incomeDesc,
                                    incomeAmount,
                                    incomeDate
                            );

                    manager.addTransaction(income);
                    dao.saveTransaction(
        "Income",incomeCategory,incomeDesc,incomeAmount,incomeDate
        
);

                    break;

                case 2:

                    

                    System.out.print(
                            "Enter Category: "
                    );

                    String expenseCategory =
                            sc.nextLine();

                    System.out.print(
                            "Enter Description: "
                    );

                    String expenseDesc =
                            sc.nextLine();

                    System.out.print(
                            "Enter Amount: "
                    );

                    double expenseAmount =
                            sc.nextDouble();

                    sc.nextLine();

                    System.out.print(
                            "Enter Date: "
                    );

                    String expenseDate =
                            sc.nextLine();

                    Transaction expense =
                            new Expense(
                                    
                                    expenseCategory,
                                    expenseDesc,
                                    expenseAmount,
                                    expenseDate
                            );

                    manager.addTransaction(expense);
                    dao.saveTransaction(
        "Expense",expenseCategory,expenseDesc,expenseAmount,expenseDate
        
);

                    break;

                case 3:

                    System.out.println(
                            "Current Balance: ₹"
                            + Transaction.balance
                    );

                    break;

                case 4:

                    manager.showTransactions();

                    break;

                case 5:

                    stats.showStatistics(manager);

                    break;

                case 6:

                    System.out.println(
                            "Thank You!"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid Choice!"
                    );
            }

        } while (choice != 6);
    }
}