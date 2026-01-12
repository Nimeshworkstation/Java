public class ninteenth {
    public static void main(String args[]) {
        int[] age = { 20, 22, 18, 35, 48, 26, 87, 70 };

        for (int j = 0; j < age.length - 1; j++) {
            for (int i = 0; i < age.length - 1; i++) {
                // if (age[i] != age[age.length - 1]) {
                if (age[i] > age[i + 1]) {
                    int temp = age[i];
                    age[i] = age[i + 1];
                    age[i + 1] = temp;
                }
            }
        }
        // }
        System.out.println("Smallest item is: " + age[0]);
        System.out.println("Largest item is: " + age[age.length - 1]);

    }

}
