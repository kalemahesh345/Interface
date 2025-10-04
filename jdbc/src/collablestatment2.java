import java.sql.*;
import java.util.Scanner;

public class collablestatment2 {

    static String url = "jdbc:mysql://localhost:3306/school";
    static String user = "root";
    static String password = "kale123";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            CallableStatement cs1 = conn.prepareCall("{CALL GetTodaysFeeCollection(?)}");
            cs1.registerOutParameter(1, Types.DECIMAL);
            cs1.execute();
            double totalFee = cs1.getDouble(1);
            System.out.println("Today's Total Fee Collection: " + totalFee);
            cs1.close();

            System.out.print("\nEnter Student ID to check pending fee: ");
            int studentId = sc.nextInt();



            CallableStatement cs2 = conn.prepareCall("{CALL GetStudentPendingFee(?, ?)}");
            cs2.setInt(1, studentId);

            cs2.registerOutParameter(2, Types.DECIMAL);
            cs2.execute();
            double pendingFee = cs2.getDouble(2);
            System.out.println("Pending Fee for Student ID " + studentId + ": ₹" + pendingFee);
            cs2.close();

            CallableStatement cs3 = conn.prepareCall("{CALL GetTodaysPaidCount(?)}");
            cs3.registerOutParameter(1, Types.INTEGER);
            cs3.execute();
            int totalStudents = cs3.getInt(1);
            System.out.println("\nNumber of Students who Paid Today: " + totalStudents);
            cs3.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }


}
}
