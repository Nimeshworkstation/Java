package constructor;

public class ConstructorParameterized {

    String name = "";

    public ConstructorParameterized(String names) {
        name = names;
        System.out.println("Hello there " + name);
    }

    public static void Second() {
        System.out.println("I am static Second Method");
    }

    public static void main(String[] args) {

        ConstructorParameterized obj1 = new ConstructorParameterized("Nimesh");

        System.out.println("This is printed from main class " + obj1.name);
        Second();

    }

}
