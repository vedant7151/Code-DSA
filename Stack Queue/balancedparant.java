import java.util.Stack;

public class balancedparant {

    public static boolean isMatching(Character i , Character top){
        if (i == ')' && top == '(') {
            return true;
        }
        else if (i == ']' && top == '[') {
            return true;
        }
        else if (i == '}' && top == '{') {
            return true;
        }
        else{
            return false;
        }
        
    }

    public static boolean isValid(String s) {
        if (s.length()%2 != 0) {
            return false;
        }

        Stack <Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '{' || s.charAt(i) == '[' || s.charAt(i) == '(') {
                st.push(s.charAt(i));
            }

            else{
                if (st.size() > 0) {
                    if (isMatching(s.charAt(i), st.peek())) {
                    st.pop();
                }
                }
                else{
                    return false;
                }
            }
        }

        if (st.size() == 0) {
            return true;
        }
    
        return false ;
    }
    public static void main(String[] args) {
        String s = "))";
        System.out.println(isValid(s));
    }
}
