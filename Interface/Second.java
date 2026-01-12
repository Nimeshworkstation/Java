package Interface;

interface Father {

    public void LastName();

    public void Parent();

}

interface Mother {

    public void Blood();

    public void Parent();

}

class Son implements Father, Mother {

    public void LastName() {

        System.out.println("I got last name from my father");
    }

    public void Blood() {
        System.out.println("I got blood from my Blood");

    }

    public void Parent() {

        System.out.println("I am Father of Nimesh");
    }
}

public class Second {
    public static void main(String[] args) {

    }

}
