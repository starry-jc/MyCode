// Video: "Immutable Nature of Strings"

public class ex225 {
    public static void main(String[] args) {
        // String variables are IMMUTABLE
        // the way "strings change" in Java is that
        //  they are done away with in memory from the previous assignment
        //  and realocated in memory to the new assignment
        String status = "";
        int totalQty = 70;

        // Two reasons for this:
        // 1. If a variable is not sitting in memory, it can't be intercepted
        // 2. If a variable isn't in memory, it isn't suscepitble to memory leaks

        if (totalQty >= 100) {
            status = "Gold";
        } else if (totalQty >= 50) {
            status = "Silver";
        }

        System.out.println(status);
    }
}
