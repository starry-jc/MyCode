public class ex131b {
    public static void main(String args[]) {
        // Video: "Variables in Methods"
        // Rule of thumb: "A variable by default is only visible
        //   within the block of code it was declared in."
        // location was declared in the method, so we can use it in the method
        String location = "Utah";
        double salesTax = .0;

        if (location == "Utah") {
            salesTax = .047;
        } else {
            salesTax = .05;
        }

        System.out.println("Your sales tax rate is " + salesTax * 100 + "%.");
    }
}