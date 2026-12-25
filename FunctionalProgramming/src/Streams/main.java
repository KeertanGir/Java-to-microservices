package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class main {

    public static void main(String [] args){

        List<Integer> numbers = Arrays.asList(10, 30, 25, 45, 50);

        System.out.println(numbers);

//        numbers.stream()
//                .filter(n -> n > 20)
//                .forEach(n-> System.out.println(n));


//        numbers.stream()
//                .map(n-> n*n)
//                .forEach(n -> System.out.println(n));

//        numbers.stream()
//                .sorted()
//                .forEach(n -> System.out.println(n));

//        numbers.stream()
//                .filter(n -> n > 20)   // Predicate
//                .map(n -> n * n)  // function
//                .forEach(n-> System.out.println(n));  // Consumer


        List<Integer> grater = numbers.stream()
                .filter(n -> n > 20)
                .collect(Collectors.toList());

        System.out.println(grater);


    }


}
