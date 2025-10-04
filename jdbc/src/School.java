import java.sql.*;
public class School {
    static String url = "jdbc:mysql://localhost:3306/school";
    static String user = "root";
    static String password = "kale123";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            Statement s1 = con.createStatement();
            String q1 = "SELECT * FROM student WHERE class = '5A'";
            ResultSet r1 = s1.executeQuery(q1);
            int count=0;
            while (r1.next()) {
                int id = r1.getInt("id");
                String name = r1.getString("name");
                String cls = r1.getString("class");

                System.out.println(id + " " + name + " " + cls);
                count++;
            }
            System.out.println("total student: " + count);

            Statement s2= con.createStatement();
            String q2 = "select * from teachers where subject=\"marathi\"";
            ResultSet r2 = s2.executeQuery(q2);
            while (r2.next()){
                int id=r2.getInt("id");
                String name=r2.getString("name");
                String subject= r2.getString("subject");
                System.out.println("id: " + id + " Teacher name: " + name + " subject: " + subject);


            }



        } catch (Exception e) {
            e.printStackTrace();
        }
}
}
