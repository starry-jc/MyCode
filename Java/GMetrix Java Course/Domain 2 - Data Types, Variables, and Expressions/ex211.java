// Video: "Data Types and Initialization 2"

public class ex211 {
    public static void main(String[] args) {
        // initializing the variable:
        // 8 bits
        byte bagSize = 12;
        // 16 bits
        char roast = 'M';
        // 32 bits
        int beans = 360;
        // 64 bits
        double price = 8.99;
        // 16 bits
        short qtySold = 3000;
        // 64 bits
        long annualQtySold = 36000l; // needs an L so that Java won't think it's an integer
        // 32 bits
        float costPerOz = .49f; // needs an F so that Java won't thinkn it's a double
        boolean caffeine = true;
    }
}

/* 
 * Example of declaring variables:
 *  byte bagSize;
 * Example of initializing variables:
 *  bagSize = 12;
 * Example of declaring and initializing variables in the same line:
 *  byte bagSize = 12;
 */