public class ex131a {
    public static void main(String args[]) {
        String location = "Utah";

        if (location == "Utah") {
            // Video: "Variables in Blocks"
            // variable only exists within the if block
            double salesTax = .047;
            System.out.println("Your sales tax rate is " + salesTax * 100 + "%.");
        }

    }
}