import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class CollableStatment {
    public static void main(String[] args) {


        String url = "jdbc:mysql://localhost:3306/sys";
        String user = "root";
        String pass = "kale123";


        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            Connection c = DriverManager.getConnection(url, user, pass);
            CallableStatement cs = c.prepareCall("{call AddEmployee(?,?)}");

            cs.setInt(1, 2);
            cs.setString(2, "mahesh");

            int flag = cs.executeUpdate();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
