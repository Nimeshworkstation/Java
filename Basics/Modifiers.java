class Animal {

    private String name;
    private String color;
    private int price;
    public String breed;

    public void setDetails(String name, String color, int price) {
        this.name = name;
        this.color = color;
        this.price = price;
    }

    public void showDetails() {
        System.out.println("Name is : " + this.name);
        System.out.println("Color is : " + this.color);
        System.out.println("Price is : " + this.price);
        System.out.println("Breed is : " + this.breed);
    }
}

public class Modifiers {

    public static void main(String[] args) {

        Animal dog = new Animal();
        dog.breed = "German Shepherd";
        dog.setDetails("Tyson", "Brown", 25000);
        dog.showDetails();

    }

}
