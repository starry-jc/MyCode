public class ex113 {
    public static void main(String args[]) {
        // adds two elements into args
        String zero = args[0];
        String one = args[1];

        // parses the Strings as ints and multiplies them
        System.out.println(Integer.parseInt(zero) * Integer.parseInt(one));
    }
}

// Video: "Command-Line Arguments"
// When you include args[#], this allows the user to input data through the cmd line
// This data gets added after "[file name]" when running a compiled java file

// javac -help - gives us different ways we can run compiler
// java -help - gives us different ways we can run java