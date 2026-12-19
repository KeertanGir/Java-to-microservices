import java.text.Format;
import java.util.Scanner;

public class TempretureConvetor {

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any temperature in Celsius : ");
        var temp = sc.nextFloat();
        var fahrenheit = ( temp * 0.9 / 50 ) + 32.0;
        System.out.printf("Celsius :  %.2f  --> Fahrenheit : %.2f   \n", temp , fahrenheit );
    }
}
