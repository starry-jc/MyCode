// Video: "String Classes and Literals"

public class ex221 {
    public static void main(String[] args) {
        // String is an object type, and object types start with a capital letter
        String product1 = "House Blend";
        String product2 = "Sumatra";

        System.out.println(product1.equals(product2));
        System.out.println("Our house specials today are " + product1 + " and " + product2 + ".");
        System.out.println("Our house specials today are " + product1.toUpperCase() + " and " + product2.toUpperCase());
        System.out.println(product1.length());
        System.out.println(product1.isEmpty());

    }
}

/* Note: when using double equals (==) to compare string objects,
 *  if a string is declared and initialized as shown above, and the
 *  contents of the two strings are the same, then Java will reuse
 *  the same object in memory if the text already exists.

 * Example:
 *  String product1 = "Sumatra";
 *  String product2 = "Sumatra";
 * 
 *  Now you have two variables pointing to the same "Sumatra" object.
 *  Using double equals (==) will result in "true" because they are
 *  both pointing to the same object.
 
 *  However, having the variables point to two different strings will
 *  cause them to have different memory addresses.
 * 
 * Example:
 *  String product1 = "House Blend";
 *  String product2 = "Sumatra";
 * 
 *  Because there are two different String objects being created, the
 *  variables will point to different objects, leading to different
 *  memory addresses.
 
 * Remember: double equals (==) is used to compare MEMORY ADDRESSES
 * of OBJECTS. It is better to use Object methods like .equals() to compare
 * ACTUAL VALUES of Strings.
 */