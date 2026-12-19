void main() {

    Scanner sc = new Scanner(System.in);

    IO.print("Enter any positive Number : ");
    var num = sc.nextInt();

    while (!checkNumber(num)){
        System.out.print("Invalid number Please Inter any positive Number : ");
        num = sc.nextInt();
    }

    printPattern(num);



}

boolean checkNumber(int num){
    if(num > 0 ){
       return true;
    }else {
        return false;
    }
}

void printPattern(int num){

    for(int i=0; i<num; i++){
        for(int j = 0; j<=i; j++){
            System.out.print(j+1 + " ");
        }
        System.out.println();
    }

}

