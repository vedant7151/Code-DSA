
import java.util.Map.Entry;
import java.util.*;


// //HashMap
// public class HashConcepts {
//     public static void main(String[] args) {
//         //Unordered
//         HashMap<String, Integer>mapper = new HashMap<>();

//         //Insertion
//         mapper.put("India", 100);
//         mapper.put("China", 120);
//         mapper.put("USA", 140);
//         System.out.println(mapper);
        
//         //search
//         if (mapper.containsKey("China")) {
//             System.out.println("Yes");
//         }
//         else{
//             System.out.println("No");
//         }
//         System.out.println( mapper.get("China"));
        
//         //Traversing
//         for( Entry<String, Integer> e : mapper.entrySet()){
//              System.out.println(e.getKey());
//              System.out.println(e.getValue());
//         }

//         Set<String> keys = mapper.keySet();
//         for(String key : keys){
//         System.out.println(key + " "+ mapper.get(key));
//         }

//     //Removal
//     mapper.remove("USA");
//     System.out.println(mapper);
//     }
// }

//HashSet
public class HashConcepts {
    public static void main(String[] args) {
        HashSet <Integer> set = new HashSet<>();

        HashMap<Integer , Integer> hash = new HashMap<>();
        List<Integer> res = new ArrayList<>();

        int nums[] = {3,2,3};
       

        System.out.println(res);

        //Insert
        // set.add(1);
        // set.add(2);
        // set.add(3);
        // set.add(1);

        //Search

        // if (set.contains(6)) {
        //     System.out.println("Exists");
        // }
        // else{
        //     System.out.println("Not Exits");
        // }


        // set.remove(1);
        // if (!set.contains(1)) {
        //     System.out.println("Not Exists");
        // }

        // System.out.println(set.size());

        // System.out.println(set);

        // Iterator it = set.iterator();

        // while (it.hasNext()) {
        //     System.out.println(it.next());
        // }

    }
}