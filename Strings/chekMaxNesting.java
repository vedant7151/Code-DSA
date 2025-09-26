public class chekMaxNesting {
    public static int maxDepth(String s) {
        StringBuilder result=new StringBuilder();
        int depth = 0;
        int count = 0;
        int maxNum = 0;
        for(char ch:s.toCharArray()){
            if(ch=='('){
                if(depth>0){
                    count++;
                }
                depth++;
                
            }
            else if (ch == ')') {
                depth--;
                count--;
            }

            if (depth == 0) {
                maxNum = Math.max(maxNum, count);
                count = 0;
            }
            
        }
        return maxNum ;
    }

    public static void main(String[] args) {
        String s = "(1)+((2))+(((3)))";
        System.out.println(maxDepth(s));
    }
}
