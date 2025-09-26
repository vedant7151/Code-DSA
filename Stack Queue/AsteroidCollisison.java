import java.util.Stack;

public class AsteroidCollisison {

    public static int calculateABS(int num1 , int num2){
        return Math.abs(num1) > Math.abs(num2) ? num1 : num2;
    }

    public static int[] asteroidCollision(int[] asteroids) {
        Stack <Integer> st = new Stack<>();

        for (int asteroid : asteroids) {
        boolean destroyed = false;

        while (!st.isEmpty() && asteroid < 0 && st.peek() > 0) {
            if (Math.abs(asteroid) > st.peek()) {
                st.pop();  // top asteroid explodes
                continue;
            } else if (Math.abs(asteroid) == st.peek()) {
                st.pop();  // both explode
            }
            destroyed = true;
            break;
        }

        if (!destroyed) {
            st.push(asteroid);
        }
    }

       if (st.isEmpty()) {
    return new int[0];
}

int[] result = new int[st.size()];
for (int i = st.size() - 1; i >= 0; i--) {
    result[i] = st.pop();
}
return result;
    }
    public static void main(String[] args) {
        int asteroids[]  = {5,-5};
        int ans[] = asteroidCollision(asteroids);
        for (int i = 0; i < ans.length; i++) {
            System.out.println(ans[i]);
        }
    }
}
