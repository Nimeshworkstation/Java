package constructor;

public class ConstructorTwo {
    int age;
    String name;

    public ConstructorTwo(int age, String name) {
        this.age = age;
        this.name = name;

    }

    public void assignData(int a, String n) {
        age = a;
        name = n;

    }

    public static void main(String[] args) {

        ConstructorTwo obj1 = new ConstructorTwo(30, "Nimeshhhhh");
        System.out.println(obj1.name + " has the age of  " + obj1.age);
        obj1.assignData(32, "Nimesh");
        System.out.println(obj1.name + " has the age of  " + obj1.age);

    }

}
