public class ReverseString {

    public static void main(String[] args){

        String str = "";

        StringBuilder undo = new StringBuilder();
        for (int i = str.length()-1;  i >= 0; i--){
            undo.append(str.charAt(i));
        }

        System.out.println( "Orignal : "+ str );
        System.out.println( "Reverse : "+ undo );

    }


}
