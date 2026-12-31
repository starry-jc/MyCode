// Video: "Casting and Conversion"

public class ex241a {
    public static void main(String[] args) {
        double bagSize = 12.9;
        int bagQty = 4;
        // integer version of bag size
        // int cast of a double results in TRUNCATION
        int bagSizeWhole = (int)bagSize;
        String bagSizeString = String.valueOf(bagSize);

        System.out.println(bagSize);
        System.out.println(bagSizeWhole);
        System.out.println(bagSizeString);
        // results in double because of implicit conversion to looser data type
        System.out.println(bagSize * bagQty);
    }
}
