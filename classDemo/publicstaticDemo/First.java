public class First {

    int x = 0;
    String name = "";

    public void displayPublic(int x, String name) {
        this.x = x;
        this.name = name;
        System.out.println(name + " has age of : " + x);
    }

    void displayPrivate(int x, String name) {

        this.x = x;
        this.name = name;
        System.out.println(name + " has age of : " + x);
    }

    static void displayStatic(int x, String name) {

        System.out.println(name + " has age of : " + x);

    }

    public static void main(String[] args) {
        First myobj = new First();
        myobj.displayPublic(32, "Nimesh");
        myobj.displayPrivate(31, "Nimesh");
        First.displayStatic(40, "nimesh");

    }

}
