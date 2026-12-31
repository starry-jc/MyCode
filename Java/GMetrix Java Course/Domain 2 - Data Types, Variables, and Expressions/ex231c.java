// Video: "Other Array Creation Methods"

public class ex231c {
    public static void main(String args[]) {
        // declare array and add values to it right away
        // curly braces are used
        String[] cocoaBrands = {"Regular", "Dark Chocolate", null, "Sugar free"};

        System.out.println(cocoaBrands[1]);

        for (String cocoa : cocoaBrands) {
            System.out.println(cocoa);
        }
    }
}
