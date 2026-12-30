public class ex131c {
    // Video: "Variables in Classes"
    // This variable needs to be outside of any methods so that it can be accessed by all methods
    // Make it static so that it can be used without an instance being created
    static double salesTax = 0;
    public static void main(String args[]) {

        String location = "Arizona";

        if (location == "Utah") {
            salesTax = .047;
        } else {
            otherStates();
        }

        System.out.println("Your sales tax rate is " + salesTax * 100 + "%.");
    }

    public static double otherStates() {
        salesTax = .05;
        return salesTax;
    }
}