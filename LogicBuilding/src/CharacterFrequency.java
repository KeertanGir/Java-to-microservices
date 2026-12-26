import java.util.HashMap;

public class CharacterFrequency {

    public static void main() {

        String str = "Programming";

        HashMap<Character, Integer> frequency = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
//            System.out.println(frequency.containsKey( str.charAt(i)));

//            if(!frequency.containsKey(str.charAt(i))){
//                frequency.put(str.charAt(i), 1 );
//            }else {
//                frequency.put(str.charAt(i), frequency.get(str.charAt(i))+1 );
//            }

            Character ch = str.charAt(i);
            frequency.put( ch, frequency.getOrDefault(ch, 0) + 1  );

        }

        frequency.forEach( ( symbol, value ) -> System.out.println( symbol + " : "+ value ) );



    }

}
