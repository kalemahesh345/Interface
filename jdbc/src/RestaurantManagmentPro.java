import java.sql.*;

public class RestaurantManagmentPro {
    private static String url = "jdbc:mysql://localhost:3306/school";
    private static String user = "root";
    private static String password = "kale123";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement psOrder = con.prepareStatement(
                    "INSERT INTO orders (customer_name, total_amount) VALUES (?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            psOrder.setString(1, "Rahul Sharma");
            psOrder.setDouble(2, 0.0);
            psOrder.executeUpdate();

            ResultSet rs = psOrder.getGeneratedKeys();
            rs.next();
            int orderId = rs.getInt(1);
            System.out.println(" Order Created: " + orderId);

            PreparedStatement psItem = con.prepareStatement(
                    "INSERT INTO order_item (order_id, item_id, quantity) VALUES (?, ?, ?)");

            // Veg Burger (id=1, qty=2)
            psItem.setInt(1, orderId);
            psItem.setInt(2, 1);
            psItem.setInt(3, 2);
            psItem.executeUpdate();

            psItem.setInt(1, orderId);
            psItem.setInt(2, 2);
            psItem.setInt(3, 1);
            psItem.executeUpdate();

            System.out.println(" Items added to order.");


            PreparedStatement psTotal = con.prepareStatement(
                    "SELECT SUM(m.price * oi.quantity) AS total " +
                            "FROM order_item oi JOIN restaurant m ON oi.item_id = m.item_id " +
                            "WHERE oi.order_id = ?");
            psTotal.setInt(1, orderId);
            ResultSet rsTotal = psTotal.executeQuery();
            rsTotal.next();
            double totalAmount = rsTotal.getDouble("total");

            PreparedStatement psUpdate = con.prepareStatement(
                    "UPDATE orders SET total_amount=? WHERE order_id=?");
            psUpdate.setDouble(1, totalAmount);
            psUpdate.setInt(2, orderId);
            psUpdate.executeUpdate();

            System.out.println(" Total Bill: " + totalAmount);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
