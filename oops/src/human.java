class Per {

    private String name;
    private int age;
    private String country;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCountry(String country) {
        this.country = country;
    }


    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCountry() {
        return country;
    }
}

public class human {
    public static void main(String[] args) {
        Per p1 = new Per();
        p1.setName("Mahesh Kale");
        p1.setAge(22);
        p1.setCountry("India");

        System.out.println("Name: " + p1.getName());
        System.out.println("Age: " + p1.getAge());
        System.out.println("Country: " + p1.getCountry());
    }
}

