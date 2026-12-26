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












    }

}
