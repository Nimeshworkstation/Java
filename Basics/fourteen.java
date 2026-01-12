public class fourteen {
    public static void main(String args[]) {

        int[] combination = { 1, -1, 2, -3, 4, 5, 6, -8, -11 };

        for (int num : combination) {
            if (num < 0) {
                continue;
            }
            System.out.println(num);
        }
    }

}
