// Video: "Parse Strings to Numbers"

public class ex241b {

    public static void main(String[] args) {
        String proposedBagSizeString = new String("11.8");
        // makes a double object to parse the String to double
        double proposedBagSize = Double.parseDouble(proposedBagSizeString);
        // makes an int object to parse the String to int
        //int proposedBagSizeWhole = Integer.parseInt(proposedBagSizeString);

        System.out.println(proposedBagSize);
        //System.out.println(proposedBagSizeWhole);

        // When converting a String, Java will only parse what it can.
        //  This string can only become a double.
    }
}
