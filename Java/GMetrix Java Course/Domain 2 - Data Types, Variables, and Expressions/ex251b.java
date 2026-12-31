// Video: "Assignment Operators"

public class ex251b {
    public static void main(String[] args) {
        int x = 15;
        int y = 7;

        // compound assignment operators
        x += y; // same as x = x + y
        System.out.println(x);

        x *= y;
        System.out.println(x);

        x -= y;
        System.out.println(x);

        x /= y;
        System.out.println(x);

        // not included in video (but is an example):
        x %= y;
        System.out.println(x);
    }
}
