public class Eight {
    public static void main(String args[]) {

        boolean isRaining = true;
        boolean isLightening = true;
        // if (isRaining) {
        // System.out.println("Bring an Umbrella");
        // } else {
        // System.out.println("No umbrella needed ");
        // }

        System.out.println(
                isRaining ? isLightening ? "Bring an Umbrella and car" : "Bring an Umbrella" : "No Umbrella needed");
    }
}