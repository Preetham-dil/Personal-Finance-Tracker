import java.sql.Connection;
import java.sql.Statement;

public class TransactionDAO {

    public void saveTransaction(

            String type,

            String category,

            String description,

            double amount,

            String date) {

        try {

            Connection con =
                    DatabaseConnection
                    .getConnection();

            Statement st =
                    con.createStatement();

            String query =

            "INSERT INTO transactions(type,category,description,amount,transaction_date) VALUES('"

            + type + "','"

            + category + "','"

            + description + "',"

            + amount + ",'"

            + date + "')";

            st.executeUpdate(query);

            System.out.println(
                    "Saved In Database Successfully!"
            );

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}