public class Twentythree {

    public int x = 33;

    public static void main(String[] args) {

        Twentythree t1 = new Twentythree();
        Twentythree t2 = new Twentythree();

        System.out.println(t1.x);
        System.out.println(t2.x);

        t1.x += 40;
        t2.x -= 33;

        System.out.println(t1.x);
        System.out.println(t2.x);

    }

}
