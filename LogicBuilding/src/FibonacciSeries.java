
public class FibonacciSeries {

    public static void main(String[] args){

        int num = 0;
        int num2 = 1;
        int fib = 0;
        System.out.println(num);
        System.out.println(num2);

        for (int i = 1; i < 10; i++) {
            fib = num + num2;
            num = num2;
            num2 = fib;
            System.out.println( fib );
        }

    }

}
