// Video: "ArrayLists and Adding Elements" & "ArrayLists and Removing Elements"

import java.util.*;

public class ex232 {

    public static void main(String[] args) {
        // Arrays can't increase size
        // ArrayLists allow programmers to add/remove items at will
        ArrayList<String> cups = new ArrayList<>();

        cups.add("Silver");
        cups.add("Black");
        cups.add("#1");
        cups.add("Maroon");

        System.out.println(cups.get(1));

        // iterator of cups
        Iterator cupList = cups.iterator();
        while (cupList.hasNext()) {
            System.out.println(cupList.next());
        }

        cups.remove("Maroon");
        cupList = cups.iterator();
        while (cupList.hasNext()) {
            System.out.println(cupList.next());
        }
    }
}
