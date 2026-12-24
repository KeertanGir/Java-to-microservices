package LembdaExpressions;

import java.util.ArrayList;

public class LembdaWithArrayList {

    public static void main(String [] args){

//        Lembda Expression With ArrayList

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Apple");

//        fruits.forEach(System.out::println);

        fruits.forEach(fruit -> {
            System.out.println(fruit);
            System.out.println(fruit.length());
        });







    }

}
