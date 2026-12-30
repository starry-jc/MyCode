class ex11a {
    public static void main (String args[]) {
        // Video: "First Java File"
        // void - no return type
        // static - method can be called without object creation

        System.out.print("Welcome to Java");

        // Video: "Signature of Main"
        // main() method serves as the starting point for running a Java file
        // main() must be declared static
        // signature - "String args[]", the area that can hold an array
            // array - group of strings
            // can be used when running java from a cmd line
    }
}

// Video: "Command-Line Arguments"
// Steps to run java file in cmd
    // 1. Click "Terminal"
    // 2. Type "javac [file name].java" to compile the file
        // 2a. If the file is in a folder in a folder, put the path url in quotes
        //     and separate folder names with a forward slash (/)
    // 3. Type "java [file name]" to run the code
        // 3a. If the file is in a folder in a folder, put "-cp" after "java"
        // 3b. Put the folder names inside of quotes separated by a forward slash
        // (/), then out of the quotes, put the file name