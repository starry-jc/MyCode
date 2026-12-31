// Video: "One-Dimensional Arrays"

public class ex231a {
    public static void main(String args[]) {
        // 1d array being declared as a 4-container array
        String[] cocoaBrands = new String[4];

        cocoaBrands[0] = "Regular";
        cocoaBrands[1] = "Dark Chocolate";
        // this can happen automatically; doesn't need to be defined
        cocoaBrands[2] = null;
        // last index number is 1 less than length
        cocoaBrands[3] = "Sugar free";

        // accessing single array element
        System.out.println(cocoaBrands[1]);

        // accessing every array element (COPIES)
        for (String cocoa : cocoaBrands) {
            System.out.println(cocoa);
        }
    }
}
