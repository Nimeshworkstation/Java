public class Sixteen {
    public static void main(String[] args) {

        int ages[] = { 20, 22, 18, 35, 48, 26, 87, 70 };

        for (int i = 0; i < ages.length; i++) {
            while (ages[i] != -1) {
                if (ages[i] > ages[i + 1]) {
                    int temp = ages[i];
                    ages[i] = ages[i + 1];
                    ages[i + 1] = temp;

                }
            }

        }
        for (int age : ages) {
            System.out.print(age + " ");
        }
    }
}
