package LembdaExpressions;

import java.util.HashSet;

public class LembdaWithSet {

    public static void main() {

        HashSet<String> names = new HashSet<>();

        names.add("Keertan");
        names.add("Parshant");
        names.add("Lakesh");
        names.add("Rohan");
        names.add("Keertan");

        names.forEach(name -> {
            System.out.println("Name : " + name);
            System.out.println("Length : " + name.length());
        });


    }
}
