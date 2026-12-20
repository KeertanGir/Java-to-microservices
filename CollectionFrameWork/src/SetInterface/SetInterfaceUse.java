package SetInterface;

import java.util.HashSet;
import java.util.TreeSet;

public class SetInterfaceUse {

    public static void main(String [] args){

        HashSet<String> fruits = new HashSet<>();
//        TreeSet<String> fruits = new TreeSet<>(); // Sorted Format

        fruits.add("Apple");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("kivi");
        fruits.add("Coconut");

        System.out.println(fruits);

        fruits.forEach(System.out::println);




    }

}
