package Queue;


class MyArrayQueue {
    int[] arr;
    int f = 0;
    int r = 0;
    int size = 0;

    MyArrayQueue(int capacity) {
        arr = new int[capacity];
    }

    void add(int val) throws Error {
        if (size == arr.length) {
            throw new Error("Queue is Full.");
        }
        arr[r++] = val;
        if (r == arr.length) r = 0; // if r reached the end move it to first
        size++;
    }

    int remove() throws Error {
        if (size == 0) {
            throw new Error("Queue is Empty.");
        }
        int frontVal = arr[f++];
        if (f == arr.length) f = 0;
        size--;
        return frontVal;
    }

    int peek() throws Error {
        if (size == 0) {
            throw new Error("Queue is Empty");
        }
        return arr[f];
    }

    void display() {
        if (size == 0) return;
        if (f >= r) {
            for (int i = f; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            for (int i = 0; i < r; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        } else {
            for (int i = f; i < r; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }
}

public class ArrayImplementationOfQueue {
    public static void main(String[] args) {
        MyArrayQueue q = new MyArrayQueue(4);

        q.add(10);
        q.add(20);
        q.display();
        System.out.println(q.remove());
        q.display();
        q.add(30);
        q.add(40);
        q.add(50);
        q.display();
        System.out.println(q.peek());
    }
}
