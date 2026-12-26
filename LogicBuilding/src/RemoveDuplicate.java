import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicate {

    public static void main(String[] args){

        int[] arr = {10, 20, 10, 30, 20, 40, 50};

        Set<Integer> distinct = new HashSet<>();

        for (int i = 0; i < arr.length ;  i++) {
            distinct.add(arr[i]);
        }

       Integer[] newArr = distinct.toArray(new Integer[0]);



        for (int i = 0; i < newArr.length - 1; i++) {
            for (int j = 0; j < newArr.length - i - 1 ; j++) {

                if( newArr[j] > newArr[j+1] ){
                    int temp = newArr[j];
                    newArr[j] = newArr[j+1];
                    newArr[j+1] = temp;
                }

            }
        }

        for (int i = 0; i < newArr.length ;  i++) {
            System.out.print(newArr[i]+ "  ");
        }












    }

}
