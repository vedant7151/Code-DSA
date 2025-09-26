import java.util.Arrays;

public class sortVowels {
    public static void findmax(String s){
        int arr[] = new int[26];
        Arrays.fill(arr, 0);
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            arr[ch-'a'] ++;
        }

        int maxVowel = 0;
        int maxConsonent = 0;

        for (int i = 0; i < arr.length; i++) {
            char ch = (char)(arr[i] + 'a');

            if (ch == 'a' || ch== 'e' || ch == 'i' || ch == 'o' || ch=='u') {
                maxVowel = Math.max(maxVowel, arr[i]);
            }
            else{
                maxConsonent = Math.max(maxConsonent, arr[i]);
            }
        }

    }

    public static boolean isVowel(char c) {
        return "AEIOUaeiou".indexOf(c) != -1;
    }

    public String sortVowelsAga(String s) {
        int numVowels = 0;
        for (int i = 0; i < s.length(); i++) {
            if (isVowel(s.charAt(i))) {
                numVowels++;
            }
        }

        if (numVowels == 0) {
            return s;
        }
        char vowels[] = new char[numVowels];
        int j = 0;

        for (int i = 0; i < s.length(); i++) {
            if (isVowel(s.charAt(i))) {
                vowels[j] = s.charAt(i);
                j++;
            }
        }

        Arrays.sort(vowels);
        int k = 0;

        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (isVowel(chars[i])) {
                chars[i] = vowels[k];
                k++;
            }
        }

        return new String(chars);
    }
}
