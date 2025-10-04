import java.sql.*;
import java.util.Scanner;

class StudentPreparedStatement {
    private static String url = "jdbc:mysql://localhost:3306/school";
    private static String user = "root";
    private static String password = "kale123";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            while (true) {
                System.out.println("\nStudent Operations");
                System.out.println("1. Search Student by Class & Roll");
                System.out.println("2. Add New Student");
                System.out.println("3. Update Student Phone");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                if (choice == 1) {

                    System.out.print("Enter Class: ");
                    String cls = sc.next();
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    String sql = "SELECT * FROM students WHERE class_name = ? AND roll_number = ?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, cls);
                    ps.setInt(2, roll);

                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        System.out.println("Student Found: " + rs.getString("name") + " | " + rs.getString("phone"));
                    } else {
                        System.out.println("No student found.");
                    }

                } else if (choice == 2) {
                    // ➕ Add student
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Class: ");
                    String cls = sc.next();
                    System.out.print("Enter Phone: ");
                    String phone = sc.next();

                    String sql = "INSERT INTO students (roll_number, name, class_name, phone) VALUES (?, ?, ?, ?)";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setInt(1, roll);
                    ps.setString(2, name);
                    ps.setString(3, cls);
                    ps.setString(4, phone);

                    int rows = ps.executeUpdate();
                    System.out.println(rows + " student added successfully.");

                } else if (choice == 3) {

                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();
                    System.out.print("Enter New Phone Number: ");
                    String phone = sc.next();

                    String sql = "UPDATE students SET phone = ? WHERE roll_number = ?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, phone);
                    ps.setInt(2, roll);

                    int rows = ps.executeUpdate();
                    System.out.println(rows + " student updated successfully.");

                } else if (choice == 4) {
                    System.out.println("Exiting...");
                    break;
                } else {
                    System.out.println("Invalid choice.");
                }
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
