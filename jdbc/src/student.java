import java.sql.Connection;
import java.sql.*;
import java.util.Scanner;

class PppPreparedStatement {
    private static String url="jdbc:mysql://localhost:3306/student";
    private static String user="root";
    private static String password="kale123";

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");


        }catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            Connection c = DriverManager.getConnection(url, user, password);
            String q = "insert into students(student_name,subject1,subject2,subject3,subject4,subject5,subject6,subject7) values (?,?,?,?,?,?,?,?)";
            PreparedStatement ps = c.prepareStatement(q);
            for(int i=0;i<2;i++) {

                System.out.println("student name");
                String name = s.nextLine();
//                s.nextLine();
                System.out.println("math");
                int math = s.nextInt();
                System.out.println("science");
                int science = s.nextInt();
                System.out.println("Hist");
                int Hist = s.nextInt();
                System.out.println("geo");
                int geo = s.nextInt();
                System.out.println("eng");
                int eng = s.nextInt();
                System.out.println("mar");
                int mar = s.nextInt();
                System.out.println("marathi");
                int marathi= s.nextInt();
                s.nextLine();


                ps.setString(1, name);
                ps.setInt(2, math);
                ps.setInt(3, science);
                ps.setInt(4, Hist);
                ps.setInt(5, geo);
                ps.setInt(6, eng);
                ps.setInt(7, mar);
                ps.setInt(8,marathi);
                ps.executeUpdate();
            }

        }catch (Exception e){
            e.printStackTrace();
 }

}
}