// Video: "Initialization, Null"

public class ex226 {
    // Null - empty
    public static void main(String[] args) {
        // this is just declaring
        String status2;
        String status = "unknown";
        int totalQty = 40;

        if (totalQty >= 100) {
            status = "Gold";
        } else if (totalQty >= 50) {
            status = "Silver";
        } else {
            status = null;
        }

        System.out.println(status);
    }
}
