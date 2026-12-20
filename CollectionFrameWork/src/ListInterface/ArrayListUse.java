package ListInterface;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayListUse {
    public static void main(String[] args){

//        ArrayList<String> fruits = new ArrayList<>();
        LinkedList<String> fruits = new LinkedList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("kivi");
        fruits.add("Apple");

        System.out.println("first Element : " +  fruits.getFirst());
        System.out.println("middle element : " + fruits.get(2));
        System.out.println("Last Element : "+ fruits.getLast());

        fruits.remove("Apple");
        System.out.println( "Fully ArrayList : " + fruits );

        fruits.forEach( fruit -> System.out.println(fruit) );



    }
}
