public class Expense extends Transaction {

    public Expense(
                   String category,
                   String description,
                   double amount,
                   String date) {

        super(
              category,
              description,
              amount,
              date);
    }

    @Override
    public void apply() {

        if (amount > balance) {

            System.out.println(
                    "Insufficient Balance!"
            );

            return;
        }

        balance = balance - amount;

        System.out.println(
                "Expense Added Successfully!"
        );

        System.out.println(
                "Current Balance: Rs" + balance
        );
    }
}