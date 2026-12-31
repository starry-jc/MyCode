// Video: "String Operators"

public class ex223 {
    public static void main(String[] args) {
        // String operators are built-in String methods
        String tea1 = "0001    Green Tea    7.99    ";
        String tea2 = "0002    White Tea    8.99    ";

        // Trims extra spaces from a String of text
        System.out.println(tea1.trim());
        System.out.println(tea2.substring(9, 18));
        System.out.println(tea1.charAt(3));
    }
}
