package LembdaExpressions;

import java.util.HashMap;
import java.util.Map;

public class LembdaWithHashMap {

    public static void main() {

        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Keertan");
        students.put(102, "Parshant");
        students.put(103, "Lakesh");
        students.put(104, "Rohan");

        students.forEach( (id, name) -> {
            System.out.println("Student : "+ id + " | Name : "+ name);
        } );

    }

}
