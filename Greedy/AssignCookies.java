import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

public class AssignCookies {

    public static int findContentChildren(int[] g, int[] s) {
        int cnt = 0;
        int i = 0;
        int j = 0;

        Arrays.sort(g); // sort greed factors
        Arrays.sort(s); // sort cookie sizes

        while (i < g.length && j < s.length) {
            if (s[j] >= g[i]) {
                cnt++;
                i++;
                j++;
            } else {
                j++; // try a bigger cookie
            }
        }
        return cnt;
    }
    public static void main(String[] args) {
        int g[] = {1,2};
        int s[] = {0,9,4,5};
        System.out.println(findContentChildren(g, s));
    }
}