public class LongestCOmmon {
    public static String longestCommonPrefix(String[] strs) {
        if (strs.length == 0 || strs.length == 1) {
            return "";
        }


     return "";   
    }
    public static void main(String[] args) {
        String[] strs = {"flowers" , "flow" , "flight"};
        // System.out.println(longestCommonPrefix(strs));
        int count = 0;
        for (int i = 0; i < strs.length; i++) {
            System.out.println(strs[i].charAt(count));
        }
    }
}
