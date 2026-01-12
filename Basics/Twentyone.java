public class Twentyone {

    static int calculator(int a, int b, int c) {
        return a + b + c;
    }

    static int calculator(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    static int calculator(int a, int b) {
        return a + b;
    }

    static float calculator(float a, float b) {
        return a + b;
    }

    static float calculator(int a, float b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(calculator(4, 4.4f));

    }

}
