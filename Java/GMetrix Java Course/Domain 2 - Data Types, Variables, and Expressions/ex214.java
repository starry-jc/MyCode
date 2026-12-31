// Video: "Primitives vs. Wrapper Object Types"

public class ex214 {
    public static void main(String[] args) {
        // primitive int
        int qty = 20;
        // Wrapper integer
        Integer reorder = new Integer("10");

        // boolean wrapper
        Boolean needsReorder = new Boolean("false");
        // boolean primitive
        boolean mustReorder = needsReorder.booleanValue();

        if (qty < reorder) {
            mustReorder = true;
        }

        System.out.println(mustReorder);
        System.out.println(reorder);
    }
}