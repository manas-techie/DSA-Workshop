package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class InterleaveTheFirstHalfOfTheQueueWithSecondHalf {
    // method 1 --> using Queue as extra space
    public void rearrangeQueue(Queue<Integer> q) {
        // code here
        Queue<Integer> helper = new LinkedList<>();

        int n = q.size();

        for (int i = 1; i <= n / 2; i++) {
            helper.add(q.remove());
        }

        for (int i = 1; i <= n / 2; i++) {
            q.add(helper.remove());
            q.add(q.remove());
        }
    }

    // method 2 using stack as extra space

    public void rearrangeQueue2(Queue<Integer> q) {
        // code here
        Stack<Integer> st = new Stack<>();

        int n = q.size();

        for (int i = 1; i <= n / 2; i++) {
            st.push(q.remove());
        }

        for (int i = 1; i <= n / 2; i++) {
            q.add(st.pop());
        }

        for (int i = 1; i <= n / 2; i++) {
            st.push(q.remove());
        }

        for (int i = 1; i <= n / 2; i++) {
            q.add(st.pop());
            q.add(q.remove());
        }

        while (!q.isEmpty()) {
            st.push(q.remove());
        }

        while (!st.isEmpty()) {
            q.add(st.pop());
        }

    }

}
