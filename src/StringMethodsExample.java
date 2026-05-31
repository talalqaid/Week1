public class StringMethodsExample {
    public static void main(String[] args) {

        String myModule = "COM410 Programming in Practice";

        System.out.println("Length is " + myModule.length() + " characters");
        System.out.println("As uppercase: " + myModule.toUpperCase());
        System.out.println("As lowercase: " + myModule.toLowerCase());
        System.out.println("\"in\" first appears at position " + myModule.indexOf("in"));
        System.out.println("\"in\" next appears at position " + myModule.indexOf("in", 16));
        System.out.println("Substring starting at position 7 is " + myModule.substring(7));
        System.out.println("Substring from position 7 to 18 is " + myModule.substring(7, 18));
    }
}