public class Income extends Transaction {

    public Income(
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

        balance = balance + amount;

        System.out.println(
                "Income Added Successfully!"
        );

        System.out.println(
                "Current Balance: Rs" + balance
        );
    }
}