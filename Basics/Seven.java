public class Seven {
    public static void main(String args[]) {

        // int a = 10, b = 20;
        // System.out.println(a++);
        // System.out.println(++b);

        // String Methods

        String description = "      My name is Nimesh Ghimire    ";
        String nameOne = "nimesh";
        String nameTwo = "nimesh";
        System.out.println(description);
        System.out.println("The length of Description is : " + description.length());
        System.out.println(description.toUpperCase());
        System.out.println(description.toLowerCase());
        // System.out.println(description.trim());
        // System.out.println(description.strip());
        System.out.println(description.stripLeading());
        System.out.println(description.stripTrailing());
        System.out.println(description.indexOf("name"));
        System.out.println(nameOne.equals(nameTwo));

        System.out.println("\" Hey there we all are here \"");
        // Removing last character
        System.out.println("Hello\b World");
        // Might show: "Hell World" (removes 'o')
        // Terminal dependent!

        // Creative uses
        System.out.println("Loading...\b\b\bdone!");
        // Shows: "Loading...done!" (backspaces over the dots)

        // Simulating typing error correction
        System.out.println("Helpo\rlo World");
        // Might show: "Hello World" (corrects 'po' to 'lo')
        System.out.println(6 > 8);
        System.out.println(7 >= 7);
    }

}
