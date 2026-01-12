public class TwentySix {
    public void fullThrottle() {
        System.out.println("The Car is going fast as it can @!");

    }

    public void maxSpeed(int x) {
        System.out.println("The maximun speed is " + x);
    }

    public static void main(String[] args) {

        TwentySix obj1 = new TwentySix();
        obj1.fullThrottle();
        obj1.maxSpeed(200);

    }

}
