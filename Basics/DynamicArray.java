import java.util.Scanner;

public class DynamicArray {

    public static String[] checkandCreateArray(String[] arr, String name) {
        int len = arr.length;
        String[] members = new String[len * 2];
        for (int i = 0; i < len; i++) {
            members[i] = arr[i];
        }
        members[len] = name;
        return members;

    }

    public static int findNext(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == null) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        String[] members = new String[2];
        do {

            System.out.println("Enter your Name or 'quit' to quit program:");
            String name = scan.nextLine();
            if (name.equalsIgnoreCase("quit")) {
                break;
            }
            try {
                int currentLocation = findNext(members);
                if (currentLocation == -1) {
                    throw new ArrayIndexOutOfBoundsException();
                } else {
                    members[currentLocation] = name;
                }

            } catch (ArrayIndexOutOfBoundsException e) {
                members = checkandCreateArray(members, name);

            }

            for (String member : members) {
                if (member == null) {
                    continue;
                }
                System.out.print(member + ",");

            }
            System.out.println();
        } while (true);

    }
}
