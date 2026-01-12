package Interface;

interface Animal {
    public void AnimalSound(String Sound);

    public void AnimalEat(String Eat);

}

class Pig implements Animal {

    public void AnimalSound(String Sound) {

        System.out.println("The sound of Pig is : " + Sound);

    }

    public void AnimalEat(String Eat) {
        System.out.println("The pig eats " + Eat);
    }
}

public class First {
    public static void main(String[] args) {

        Pig obj1 = new Pig();
        obj1.AnimalEat("grass, meat, everything");
        obj1.AnimalSound("Ghwaaa Ghwaaaa Ghwaaaa ");

    }

}
