package constructor;

public class ConstructorThree {
    int age;
    String name;

    public ConstructorThree(String name) {
        this(20, name);

    }

    public ConstructorThree(int age, String name) {
        this.age = age;
        this.name = name;

    }

    public static void main(String[] args) {
        ConstructorThree obj1 = new ConstructorThree("Nimesh");
        System.out.println(obj1.name + " has a age of " + obj1.age);
        ConstructorThree obj2 = new ConstructorThree(22, "Niket");
        System.out.println(obj2.name + " has a age of " + obj2.age);

    }

}
