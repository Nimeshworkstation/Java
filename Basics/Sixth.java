public class Sixth {
    public static void main(String[] args) {

        // widening type casting
        // --------------------

        byte byte_number = 10;
        short shourt_number = byte_number;
        int int_number = shourt_number;
        long long_number = int_number;
        float float_number = long_number;
        double double_number = float_number;
        System.out.println(byte_number);
        System.out.println(shourt_number);
        System.out.println(int_number);
        System.out.println(long_number);
        System.out.println(float_number);
        System.out.println(double_number);

        // Narrow Type casting
        // ------------------
        System.out.println("================================");

        float_number = (float) double_number;
        long_number = (long) float_number;
        int_number = (int) long_number;
        shourt_number = (short) int_number;
        byte_number = (byte) shourt_number;

        System.out.println(byte_number);
        System.out.println(shourt_number);
        System.out.println(int_number);
        System.out.println(long_number);
        System.out.println(float_number);
        System.out.println(double_number);

    }

}
