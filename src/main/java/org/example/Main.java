import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Main {
    public static void main(String[] args) throws Exception {


        Connection conn = DBConnection.getConnection();


        String insert = "INSERT INTO bank_account (account_number, customer_id, balance, active, account_type) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(insert);
        ps.setString(1, "ACC10");
        ps.setLong(2, 1);
        ps.setDouble(3, 1000);
        ps.setBoolean(4, true);
        ps.setString(5, "SAVINGS");
        ps.executeUpdate();
        System.out.println("INSERT OK");


        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM bank_account");
        while (rs.next()) {
            System.out.println(rs.getString("account_number") + " | " + rs.getDouble("balance") + " | " + rs.getString("account_type"));
        }


        String update = "UPDATE bank_account SET balance = ? WHERE account_number = ?";
        PreparedStatement ups = conn.prepareStatement(update);
        ups.setDouble(1, 2500);
        ups.setString(2, "ACC10");
        ups.executeUpdate();
        System.out.println("UPDATE OK");


        String delete = "DELETE FROM bank_account WHERE account_number = ?";
        PreparedStatement dps = conn.prepareStatement(delete);
        dps.setString(1, "ACC10");
        dps.executeUpdate();
        System.out.println("DELETE OK");


        conn.close();
    }
}
