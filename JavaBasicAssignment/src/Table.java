void main() {
    Scanner sc = new Scanner(System.in);
    IO.print("Enter any number : ");
    var num = sc.nextInt();
    while(num < 0){
        IO.print("Enter any positive number only : ");
        num = sc.nextInt();
    }

    for(int i = 1; i<= 10; i++){
        IO.println( num +" * "+ i + " = " + (num * i));
    }

}