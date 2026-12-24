package FunctionalInterface;

import java.util.EnumMap;
import java.util.Enumeration;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

@FunctionalInterface
interface Greeting{
    void sayHello();

}

@FunctionalInterface
interface Addition{
    int addition(int a, int b);
}

public class main {

    static void main() {

//        Greeting greeting = () -> System.out.println("Hello How are you");
//        greeting.sayHello();

        Addition addition = (a, b) -> a + b;
        int sum = addition.addition(12, 45);
        System.out.println("Sum is : "+ sum);


        Predicate<Integer> isEven = number -> number % 2 == 0;
        System.out.println(isEven.test(10));

        Function<Integer, Integer> square = num -> num * num ;
        System.out.println(square.apply(2));


    }

}
