
void main() {

    Scanner sc = new Scanner(System.in);
    var flag = true;

while(flag) {
    IO.print("Calculator Menu \n");
    IO.print("1. Addition \n");
    IO.print("2. Substraction \n");
    IO.print("3. Multiplication \n");
    IO.print("4. Division \n");
    IO.print("0. exit \n\n");

    IO.print("Choose Any Option : ");
    var op = sc.nextInt();




    switch (op) {
        case 0 -> System.exit(0);
        case 1 ->{
            IO.print("Enter any number : ");
            var a = sc.nextInt();
            IO.print("Enter any 2nd Number : ");
            var b = sc.nextInt();
            addition( a, b);
        }
        case 2 ->{
            IO.print("Enter any number : ");
            var a = sc.nextInt();
            IO.print("Enter any 2nd Number : ");
            var b = sc.nextInt();
            substaction(a, b);
        }
        case 3 -> {
            IO.print("Enter any number : ");
            var a = sc.nextInt();
            IO.print("Enter any 2nd Number : ");
            var b = sc.nextInt();
            multiplication( a, b);
        }
        case 4 ->{
            IO.print("Enter any number : ");
            var a = sc.nextInt();
            IO.print("Enter any 2nd Number : ");
            var b = sc.nextInt();
            division(a, b);
        }
        default ->  {
            System.out.println( "Invalid Option / Choice" );
        }
    }

}
}

void addition(int a, int b){
    System.out.println("Sum is "+ (a+b));
}

void substaction(int a, int b){
    System.out.println("Sub is "+ (a-b));
}

void multiplication(int a, int b){
    System.out.println("Multiplication is "+ (a*b) );
}

void division(int a, int b){
    if(b == 0){
        System.out.println("0 is not be Divided by any number Cause ArithmeticException");
    }else {
        System.out.println("Division is " + (a / b));
    }
}