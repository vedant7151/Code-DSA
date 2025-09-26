

public class checkAnagram {

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

         int[] freq = new int[26]; // for lowercase letters a-z

        // Count characters in s
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Check and remove characters in t
        for (char ch : t.toCharArray()) {
            if (freq[ch - 'a'] > 0) {
                freq[ch - 'a']--;
            } else {
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        String s = "rat";
        String t = "nag";
        System.out.println(isAnagram(s, t));
    }
}