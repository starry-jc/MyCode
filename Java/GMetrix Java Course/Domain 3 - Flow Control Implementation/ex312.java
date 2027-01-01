// Video: "Single-Line vs. Block Statements"

public class ex312 {
    public static void main (String args[]) {
        int amount = 2;

        // single-line if statement
        //  can be used whenever you have a single if-else situation
        //  if amount > 2, use whatever is after ?. otherwise, use whatever after :
        String msg = amount > 2 ? "Enjoy a free coaster with your order" : "Thank you for your order";

        System.out.println(msg);
    }
}
