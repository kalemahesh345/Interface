import java.sql.*;


public class main {
    private static String url="jdbc:mysql://localhost:3306/school";
    private static String username="root";
    private static String password="kale123";

    public static void main(String args[]){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        try{
            Connection c=DriverManager.getConnection(url,username,password);
            Statement s=c.createStatement();
            String qurery="select * from employees";
            ResultSet r=s.executeQuery(qurery);
            while (r.next()){
                int id=r.getInt("Id");
                String n=r.getString("Username");
                String p=r.getString("Passwords");

                System.out.println(id+" "+username+" "+password);
            }
        }catch (Exception e){
            e.printStackTrace();
        }



    }
}
