
import java.util.ArrayList;

public class PascalTriangle {

    public static void main(String[] args) {
        int n = 5;
        ArrayList<ArrayList<Integer>> x = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            int val = 1;

            for (int j = 0; j <= i; j++) {
                row.add(val);
                // Compute next value in row using nCr recurrence
                val = val * (i - j) / (j + 1);
            }

            x.add(row);
        }

        // Print result
        for (ArrayList<Integer> row : x) {
            System.out.println(row);
        }
    }
}
