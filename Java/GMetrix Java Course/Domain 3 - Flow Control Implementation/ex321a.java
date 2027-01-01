// Video: "While Loop"

public class ex321a {
    public static void main(String[] args) {
        int totalOrders = 4;
        int orderCount = 1;

        // while loop has two parts to it:
        //  condition & what to do while condition is true
        while (orderCount < totalOrders) {
            System.out.println("An order will be sent to you in " + orderCount * 30 + " days");
            // add one to the order count
            orderCount++;
        }
    }
}
