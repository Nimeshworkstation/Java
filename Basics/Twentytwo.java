public class Twentytwo {
    static int facto(int fact) {
        if (fact == 1)
            return 1;
        return fact * facto(fact - 1);
    }

    static int add(int num) {
        if (num == 1) {
            return 1;
        }
        return num + add(num - 1);
    }

    static int addition(int start, int end) {
        if (start > end)
            return 0;
        else {
            return start + addition(start + 1, end);
        }

    }

    public static void main(String[] args) {
        System.out.println(facto(5));
        System.out.println(add(10));
        System.out.println(addition(5, 10));

    }

}
