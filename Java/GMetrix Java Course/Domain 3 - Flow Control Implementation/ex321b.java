// Video: "Do While Loop"

public class ex321b {
    public static void main(String[] args) {
        int totalOrders = 1;
        int orderCount = 1;

        // do this at least once
        do {
            System.out.println("An order will be sent to you in " + orderCount * 30 + " days");
            orderCount++;
        } while (orderCount < totalOrders); // keep this loop going while this is true
    }
}
