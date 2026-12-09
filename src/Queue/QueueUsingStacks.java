package Queue;

import java.util.Stack;

//Leetcode 232

// ---> Add Efficient Approach
class MyStackQueue {
    Stack<Integer> st = new Stack<>();
    Stack<Integer> helper = new Stack<>();

    public MyStackQueue() {

    }

    // O(1)
    public void push(int x) {
        st.push(x);
    }

    // O(n) & O(n)
    public int pop() {
        while (st.size() > 1) {
            helper.push(st.pop());
        }
        int val = st.pop();
        while (!helper.isEmpty()) {
            st.push(helper.pop());
        }
        return val;
    }

    // O(n) & O(n)
    public int peek() {
        while (st.size() > 1) {
            helper.push(st.pop());
        }
        int val = st.peek();
        while (!helper.isEmpty()) {
            st.push(helper.pop());
        }
        return val;
    }

    // O(1)
    public boolean empty() {
        return st.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */


// ----> Remove Efficient Approach
class MyStackQueue2 {
    Stack<Integer> st = new Stack<>();
    Stack<Integer> helper = new Stack<>();

    public MyStackQueue2() {

    }

    // O(n) & O(n)
    public void push(int x) {
        if (st.isEmpty()) st.push(x);
        else {
            while (!st.isEmpty()) {
                helper.push(st.pop());
            }
            st.push(x);
            while (!helper.isEmpty()) {
                st.push(helper.pop());
            }
        }
    }

    // O(1)
    public int pop() {
        return st.pop();
    }

    // O(1)
    public int peek() {
        return st.peek();
    }

    // O(1)
    public boolean empty() {
        return st.isEmpty();
    }
}

public class QueueUsingStacks {
    public static void main(String[] args) {

    }
}
