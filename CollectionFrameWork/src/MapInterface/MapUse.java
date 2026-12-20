package MapInterface;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;

public class MapUse {

    static void main() {
//        HashMap<Integer, String> students = new HashMap<>();

        TreeMap<Integer, String> students = new TreeMap<>();


        students.put(11 ,"Sunny");
        students.put(101 ,"Keertan");


        System.out.println(students);


        students.forEach((id , name) -> System.out.println( "Id : "+ id + " Name : "+ name ) );


    }





}
