import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeating {

    public static void main() {

        String str = "Sunny";

        Map<Character, Integer> frequency = new LinkedHashMap<>();

        for (int i = 0; i < str.length(); i++) {
            Character ch = str.charAt(i);
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }

        Character firstNonRepeating = ' ';

        for (int i = 0; i < str.length(); i++) {

            if(frequency.get(str.charAt(i)) == 1){
                firstNonRepeating = str.charAt(i);
                break;
            }
        }

        System.out.println(firstNonRepeating);

    }
}
