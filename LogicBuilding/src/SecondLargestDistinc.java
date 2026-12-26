public class SecondLargestDistinc {

    public static void main() {

        int[] arr = {10, 5, 20, 8, 20, 15};

        int highest = Integer.MIN_VALUE;
        int secondhighest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if(arr[i] > highest){
                secondhighest = highest;
                highest = arr[i];
//                System.out.println( "! -- > "+ highest + " : " + secondhighest );
            }else if(arr[i] < highest && arr[i] > secondhighest){
                secondhighest = arr[i];
//                System.out.println( "% -- > "+ highest + " : " + secondhighest );
            }
        }

        if (secondhighest == Integer.MIN_VALUE) {
            System.out.println("Second largest does not exist");
        } else {

            System.out.println("Second Highest Value is : " + secondhighest);
        }

    }

}
