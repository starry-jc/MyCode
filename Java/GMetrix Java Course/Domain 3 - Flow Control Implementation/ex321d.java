// Video: "For Each Loop"

public class ex321d {
    public static void main(String[] args) {
        String[] cocoaBrands = new String[4];

        cocoaBrands[0] = "Regular";
        cocoaBrands[1] = "Dark Chocolate";
        cocoaBrands[2] = null;
        cocoaBrands[3] = "Sugar free";

        // for each loop doesn't require us to determine the number of times to run it;
        //  it is just determined by array size
        //  : - each
        for (String cocoa : cocoaBrands) {
            System.out.println(cocoa);
        }

    }
}
