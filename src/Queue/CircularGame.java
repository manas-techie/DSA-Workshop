package Queue;

import java.util.LinkedList;
import java.util.Queue;


//Leetcode 1823
//Time Complexity O(n*k) Auxiliary Space O(n)
public class CircularGame {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q = new LinkedList<>();

        for (int i = 1; i <= n; i++) {
            q.add(i);
        }

        while (q.size() > 1) {

            int size = q.size();
            int rotations = (k - 1) % size;
            for (int i = 1; i <= rotations; i++) {
                q.add(q.remove());
            }
            q.remove();

        }


        return q.peek();

    }
}
