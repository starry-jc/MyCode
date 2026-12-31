// Video: "String.format Methods"

public class ex222 {
    public static void main(String[] args) {
        String product1 = "House Blend";
        String product2 = "Sumatra";

        System.out.println("|" + product1 + "|");
        // %s - display as a String
        // adding a 20 before the s controls the length of the String
        System.out.println(String.format("|%20s|", product2));
    }
}

// Note: the same trick can be used with System.out.printf().