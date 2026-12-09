package Queue;

import java.util.LinkedList;
import java.util.Queue;

//Leetcode 225
// -------> Add Efficient Approach
class MyStack {

    Queue<Integer> q = new LinkedList<>();

    public MyStack() {

    }

    // O(1)
    public void push(int x) {
        q.add(x);
    }

    // O(n)
    public int pop() {
        for (int i = 1; i < q.size(); i++) {
            q.add(q.remove());
        }
        return q.remove();
    }

    // O(n)
    public int top() {
        for (int i = 1; i < q.size(); i++) {
            q.add(q.remove());
        }
        int topVal = q.remove();
        q.add(topVal);
        return topVal;
    }

    // O(1)
    public boolean empty() {
        return q.isEmpty();
    }
}


// ------> Remove Efficient Approach
class MyStack2 {

    Queue<Integer> q = new LinkedList<>();

    public MyStack2() {

    }

    // O(n)
    public void push(int x) {
        int n = q.size();
        q.add(x);
        for (int i = 1; i <= n; i++) {
            q.add(q.remove());
        }
    }

    // O(1)
    public int pop() {
        return q.remove();
    }

    // O(1)
    public int top() {
        return q.peek();
    }

    // O(1)
    public boolean empty() {
        return q.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */


public class StackImplemationUsingQueues {
}
