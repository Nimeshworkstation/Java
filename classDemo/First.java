package classDemo;

public class First {
    String name = "";
    int age = 0;

    public void print(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println(this.name + " has age : " + this.age);
    }
}
