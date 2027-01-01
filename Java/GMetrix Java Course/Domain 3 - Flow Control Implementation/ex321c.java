// Video: "For Loop"

public class ex321c {
    public static void main(String args[]) {
        String[] cocoaBrands = new String[4];

        cocoaBrands[0] = "Regular";
        cocoaBrands[1] = "Dark Chocolate";
        cocoaBrands[2] = null;
        cocoaBrands[3] = "Sugar free";

        // for - for this number of times
        // while loop is conditional
        for (int c=0; c<cocoaBrands.length; c++) { // c++ means add one to c for every iteration
            System.out.println(cocoaBrands[c]);
        }
    }
}
