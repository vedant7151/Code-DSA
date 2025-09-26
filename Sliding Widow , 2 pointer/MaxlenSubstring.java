public class MaxlenSubstring {

    public static int lengthOfLongestSubstring(String s) {

        int res = 0;
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            int index = ans.indexOf(String.valueOf(ch));
            if (index != -1) {
                // Remove characters from the beginning up to the repeated character
                ans.delete(0, index + 1);
            }

            ans.append(ch);
            res = Math.max(res, ans.length());

        }

        return res;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("bbbb"));
    }
}
