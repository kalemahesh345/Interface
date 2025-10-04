import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class RestorantManajment {
    private static String url = "jdbc:mysql://localhost:3306/school";
    private static String user = "root";
    private static String password = "kale123";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            Statement s = con.createStatement();
            System.out.println(" All Menu Items:");
            ResultSet r = s.executeQuery("SELECT * FROM restaurant");
            while (r.next()) {
                System.out.println(r.getInt("item_id") + " . " + r.getString("name")+ " - " + r.getDouble("price")+ " - " +r.getString("category"));

            }
            System.out.println("Only beverages in table: ");
            ResultSet r2 = s.executeQuery("SELECT * FROM restaurant WHERE category='Beverage'");
            while (r2.next()) {
                System.out.println(r2.getString("name") + " = " + r2.getDouble("price"));
            }
            ResultSet r3 = s.executeQuery("SELECT COUNT(*) AS total FROM restaurant");
            if (r3.next()) {
                System.out.println("Total Items: " + r3.getInt("total"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
