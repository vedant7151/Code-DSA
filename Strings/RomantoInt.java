import java.util.HashMap;

public class RomantoInt {
    public static int romanToInt(String s) {
        if (s.length() == 0) {
            return 0;
        }
         HashMap<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int result = 0;

        for (int i = 0; i < s.length(); i++) {
            int value = map.get(s.charAt(i));
            if (i < s.length() - 1 && value < map.get(s.charAt(i + 1))) {
                result -= value; // Subtract if current < next
            } else {
                result += value;
            }
        }

        return result;
    }
    public static void main(String[] args) {
        String s = "";
        System.out.println(romanToInt(s));
    }
}
