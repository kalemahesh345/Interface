import java.security.PrivateKey;

class Employe{

    private int Emp_id;
    private String Emp_name;
    private double Emp_salary;

    public  void setEmp_id(int Emp_id){
        this.Emp_id= Emp_id;

    }
    public void setEmp_name(String Emp_name){
        this.Emp_name=Emp_name;
    }
    public void setEmp_salary(double Emp_salary){
        this.Emp_salary=Emp_salary;
    }

    public int getEmp_id() {
        return Emp_id;
    }

    public String getEmp_name() {
        return Emp_name;
    }

    public double getEmp_salary() {
        return Emp_salary;
    }
}



public class employ {
    public static void main(String[] args){
        Employe e1 = new Employe();
        e1.setEmp_id(1);
        e1.setEmp_name("Mahesh Kale");
        e1.setEmp_salary(25000);

        System.out.println("Emp_id: "+ e1.getEmp_id());
        System.out.println("Emp_name: "+e1.getEmp_name());
        System.out.println("Emp_salary: "+e1.getEmp_salary());

    }
}
