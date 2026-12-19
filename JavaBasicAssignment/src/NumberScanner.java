void main() {
    
    Scanner sc = new Scanner(System.in);

    IO.print("Enter any Number : ");
    var num = sc.nextInt();

    String posAndNeg = findPosAndNeg(num);

    if(findEvnOdd(num)){
        System.out.println("Number is Even & " + posAndNeg);
    }else {
        System.out.println("Number is Odd & " + posAndNeg);
    }

}

String findPosAndNeg(int num){
    if(num > 0)
        return "Number "+ num + " is Positive" ;
    else if(num < 0)
        return "Number "+ num +" is Negative";
    else{
        return "Number is 0";
    }
}

boolean findEvnOdd(int num){
    return num % 2 == 0;
}