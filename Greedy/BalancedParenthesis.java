public class BalancedParenthesis {
//wrong 
    public static boolean checkValidString(String s) {
        if (s == null || s.length()== 0) {
            return false;
        }

        int open = 0;
        int sp = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open++;
            }
            else if (s.charAt(i) == '*') {
                sp++;
            }
            else{

                if (open>=1 ) {
                    open--;
                }
                else if (sp > 0) {
                    sp--;
                }
            }
        }

        if (open == sp) {
            return true;
        }
        else if (open>0) {
            return false;
        }

        return true;
    }
    public static void main(String[] args) {
        String s = "(((((()*)(*)*))())())(()())())))((**)))))(()())()";
        System.out.println(checkValidString(s));
    }
}
