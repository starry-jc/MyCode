// Video: "Command-Line Arguments"

public class ex113 {
    public static void main(String args[]) {
        // adds two elements into args
        String zero = args[0];
        String one = args[1];

        // parses the Strings as ints and multiplies them
        System.out.println(Integer.parseInt(zero) * Integer.parseInt(one));
    }
}

/* 
 * Steps to run java file in cmd
     * 1. Click "Terminal"
     * 2. Type "javac [file name].java" to compile the file
         * 2a. If the file is in a folder in a folder, put the path url in quotes
         *     and separate folder names with a forward slash (/)
     * 3. Type "java [file name]" to run the code
         * 3a. If the file is in a folder in a folder, put "-cp" after "java"
         * 3b. Put the folder names inside of quotes separated by a forward slash
         * (/), then out of the quotes, put the file name

 * When you include args[#], this allows the user to input data through the cmd line
 * This data gets added after "[file name]" when running a compiled java file

 * javac -help - gives us different ways we can run compiler
 * java -help - gives us different ways we can run java
 */