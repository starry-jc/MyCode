// Video: "Nesting Branch Statements"

public class ex313 {
    public static void main (String args[]) {
        String customerStatus = "Gold";
        int bagQty = 8;
        double discount = 0;
        String discountMessage;

        // nesting - one condition inside of another
        if (customerStatus == "Gold") {
            if (bagQty >= 10) {
                discount = .1;
            } else {
                discount = .05;
            }
        } else if (customerStatus == "Silver") {
            if (bagQty >= 10) {
                discount = .05;
            } else {
                discount = .02;
            }
        }

        discountMessage = "Congratulations. Your " + customerStatus + " status gets you a " + discount * 100 + "% discount.";
        System.out.println(discountMessage);
    }
}
