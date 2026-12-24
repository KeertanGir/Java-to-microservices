package FunctionalInterface;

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


    }

}
