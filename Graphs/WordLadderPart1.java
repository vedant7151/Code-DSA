import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class WordLadderPart1 {
    public static class Pair{
        String str;
        int second;

        Pair(String str , int second){
            this.second = second;
            this.str = str;
        }
    }

    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(beginWord, 1));
        HashSet<String> st = new HashSet<>();
        int len = wordList.size();
        for (int i = 0; i < len; i++) {
            st.add(wordList.get(i));
        }
        st.remove(beginWord);

        
        while (!q.isEmpty()) {
            System.out.println("Loop start");
            String word = q.peek().str;
            int steps = q.peek().second;
            q.poll();
            if (word == endWord) {
                return steps;
            }

            for(int i = 0 ; i< word.length();i++){
                for(char ch = 'a' ; ch<= 'z' ; ch++){
                    char replacedCharArray[] = word.toCharArray();
                    replacedCharArray[i] = ch;
                    String replacedWord = new String(replacedCharArray);
                    if (st.contains(replacedWord) == true) {
                        st.remove(replacedWord);
                        q.add(new Pair(replacedWord, steps+1));
                    }
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        ArrayList<String> st = new ArrayList<>();
        st.add("hot");
        st.add("dot");
        st.add("dog");
        st.add("lot");
        st.add("log");
        st.add("cog");
        
        System.out.println(ladderLength("hit", "cog",st ));
    }
}
