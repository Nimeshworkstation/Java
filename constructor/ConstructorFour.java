package constructor;

public class ConstructorFour {

    int id;
    String name;
    String department;
    double salary;

    public ConstructorFour(int id, String name) {
        this(id, name, "unassigned");

    }

    public ConstructorFour(int id, String name, String department) {
        this(id, name, department, 10000);

    }

    public ConstructorFour(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;

    }

    public static void main(String[] args) {

        ConstructorFour obj1 = new ConstructorFour(13341, "Nimesh");
        System.out.println(
                "Name : " + obj1.name + "\n" + "ID : " + obj1.id + "\n" + "Department : " + obj1.department + "\n"
                        + "Salary : "
                        + obj1.salary);

    }

}
