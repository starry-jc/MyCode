// Video: "Import and Use the Scanner Class"

import java.util.Scanner;

public class ex122 {
    public static void main(String args[]) {
        // in - input
        Scanner in = new Scanner(System.in);
        System.out.println("Thank you for visiting us. What is your name?");
        String name = in.nextLine();
        System.out.println("Welcome, " + name);

        in.close();
    }
}

// The right-click "Run Code" method won't work with inputs
// Must use terminal