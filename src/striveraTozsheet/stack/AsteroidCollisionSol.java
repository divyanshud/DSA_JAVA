package striveraTozsheet.stack;

import java.util.Arrays;
import java.util.Stack;

public class AsteroidCollisionSol {

        public int[] asteroidCollision(int[] asteroids) {
            if (asteroids.length<=1){
                return asteroids;
            }
            Stack<Integer> st = new Stack<>();
            for (int asteroid : asteroids) {
                if (asteroid > 0) {
                    st.push(asteroid);
                } else {
                    while (!st.empty() && st.peek()>0 && st.peek() < Math.abs(asteroid)) st.pop();

                    if (!st.isEmpty() && st.peek()==Math.abs(asteroid)) {
                        st.pop();
                    } else if(st.isEmpty() || st.peek()<0){
                        st.push(asteroid);
                    }
                }
            }
            int[] result = new int[st.size()];
            for (int i = st.size() - 1; i >= 0; --i) {
                result[i] = st.pop();
            }

            return result;
        }

    public static void main(String[] args) {
        int []arr = new int[] {4,7,1,1,2,-3,-7,17,15,-16};
        AsteroidCollisionSol ac = new AsteroidCollisionSol();
        System.out.println(Arrays.toString(ac.asteroidCollision(arr)));

    }
}
