
void main() {

    int withdrawal = 1000;
    int balance = 8000;

    try {
        if(withdrawal > balance){
            throw new InSuficientBalanceException("Invalided InSufficient Amount to withdrawal ");
        }
        System.out.println("Successfully Withdrawal");
    }catch (InSuficientBalanceException exception){
        System.out.println(exception.getMessage());
    }


}
