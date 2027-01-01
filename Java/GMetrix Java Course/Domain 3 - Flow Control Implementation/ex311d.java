// Video: "Switch Statements"

public class ex311d {
    public static void main (String args[]) {
        int amount = 3;

        // switch assumes that after a match, all of the cases after should take place
        switch (amount) {
            case 4: // no operators allowed
                System.out.println("Four bag order? We'll throw in another bag for free.");
                break; // break - break out of this code

            case 3:
                System.out.println("Three bags? We'll toss in another 1/2 bag.");
                break;

            case 2:
                System.out.println("Two bags? Enjoy a free coaster on us.");
                break;

            // in all other cases
            default:
                System.out.println("Thank you for your order.");
        }
    }
}
