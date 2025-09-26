import java.util.ArrayList;

public class Representation {


    public static void main(String[] args) {
        
        //Using Adjacency List
        ArrayList<ArrayList<Integer> > adj = new ArrayList<>();
        int n = 3;
        int m = 3;

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<Integer>());
        }

        // edge 1-2
        adj.get(1).add(2);
        adj.get(2).add(1);

        //edge 2-3
        adj.get(2).add(3);
        adj.get(3).add(2);

        //Printing the edges
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < adj.get(i).size(); j++) {
                System.out.print(adj.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }
}