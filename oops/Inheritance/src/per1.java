class Person1 {
    protected String name;
    protected int age;

    public Person1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee1 extends Person1 {
    protected double salary;

    public Employee1(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Salary: ₹" + salary);
    }
}

class Manager extends Employee1 {
    private String department;

    public Manager(String name, int age, double salary, String department) {
        super(name, age, salary);
        this.department = department;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Department: " + department);
    }
}

public class per1{
    public static void main(String[] args) {
        Person person = new Person("Rahul", 25);
        person.display();

        System.out.println();

        Employee employee = new Employee("Sneha", 30, 50000);
        employee.display();

        System.out.println();

        Manager manager = new Manager("Amit", 40, 80000, "Sales");
        manager.display();
    }
}
