package Queue;


class Node {
    int val;
    Node next;

    Node(int val) {
        this.val = val;
    }
}

class MyQueue {
    Node head;
    Node tail;
    int size = 0;

    void add(int val) {
        Node temp = new Node(val);
        if (size == 0) head = tail = temp;
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    int remove() throws Error {
        if (size == 0) {
            throw new Error("Queue is Empty.");
        }

        int front = head.val;
        head = head.next;
        size--;
        return front;
    }

    int peek() throws Error {
        if (size == 0) {
            throw new Error("Queue is Empty.");
        }
        return head.val;
    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class LLImplementatonOfQueue {
    public static void main(String[] args) {
        MyQueue q = new MyQueue();

        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);

        q.display();

        System.out.println(q.remove());

        q.display();

        System.out.println(q.peek());
    }
}
