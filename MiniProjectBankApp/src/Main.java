void main() {

    Scanner sc = new Scanner(System.in);

    System.out.print( "Enter Your Name : " );
    String name = sc.nextLine();

    double balance = 1000.00;

    int ch;

    do {

        System.out.println("++++  BANK APP ++++");
        System.out.println("Welcome, "+ name );
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdrawal Money");
        System.out.println("4. Exit");

        System.out.println();
        System.out.print("Enter Your Choice : ");
        ch = sc.nextInt();

        switch (ch) {
            case 1: {
                System.out.printf("Dear, %s your Balance is : %.2f\n\n", name ,  balance);
                break;
            }

            case 2: {
                System.out.print("Enter Balance You want to deposit : ");
                var deposit = sc.nextDouble();

                if(deposit > 0){
                    balance += deposit;
                    System.out.println("Deposit Successfully");
                }else{
                    System.out.println("Invalid Deposit Amount, It Should be Positive");
                }
                break;
            }

            case 3: {
                System.out.print("Enter Amount You want to Withdrawal : ");
                var withdrawal = sc.nextDouble();

                if(withdrawal <= 0){
                    System.out.println("Invalid Deposit Amount, It Should be Positive");
                }else if(withdrawal <= balance){
                    balance -= withdrawal;
                    System.out.println("Withdrawal Successfully");
                }else  {
                    System.out.println("Insufficient amount to withdrawal");
                }
                break;



            }

            case 4 : {
                System.out.println("Thank you For using Bank App "+ name);
                break;
            }

            default: {
                System.out.println("Invalid Input, please read Manu Properly");
            }

        }

    }while (ch != 4);


}
