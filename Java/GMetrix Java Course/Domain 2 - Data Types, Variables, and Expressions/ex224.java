// Video: "Primitive Data Type to String Conversion"

public class ex224 {
    public static void main(String args[]) {
        String name = "Tracy";
        int qty = 5;
        String product = "Mint Cocoa";

        // This can be used to transform a specific Wrapper class type into a String
        System.out.println(name + " thank you for your order of "
            + Integer.toString(qty) + " cans of " + product + ".");

        // This can be used to find the value of any primitive value automatically without
        //  having to know its data type
        System.out.println(name + " thank you for your order of "
            + String.valueOf(qty) + " cans of " + product + ".");
    }
}

// Note: this can be done without converting to String. Java can automatically do this
//  unless you are doing math oeprations.