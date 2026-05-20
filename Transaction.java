public abstract class Transaction {

    
    protected String category;
    protected String description;
    protected double amount;
    protected String date;

    protected static double balance = 0;

    public Transaction(
                       String category,
                       String description,
                       double amount,
                       String date) {

        this.category = category;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public abstract void apply();
}
