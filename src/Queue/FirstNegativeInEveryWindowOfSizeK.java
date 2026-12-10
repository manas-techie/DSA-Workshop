package Queue;

import java.util.*;

//GFG
public class FirstNegativeInEveryWindowOfSizeK {

    // Brute Force Method
    // Time Complexity O(n*k) Auxiliary Space O(1)
    public static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        List<Integer> ans = new ArrayList<>();
        int n = arr.length;
        for (int i = 0; i < n - k + 1; i++) {
            boolean noNegativeFlag = true;
            for (int j = i; j < i + k; j++) {
                if (arr[j] < 0) {
                    ans.add(arr[j]);
                    noNegativeFlag = false;
                    break;
                }
            }
            if (noNegativeFlag == true) {
                ans.add(0);
            }
        }

        return ans;
    }

    // Optimized Solution -- using Queue
    // Time Complexity O(n) Auxiliary Space O(n)
    public static List<Integer> firstNegInt2(int arr[], int k) {
        // code here
        List<Integer> ans = new ArrayList<>();
        int n = arr.length;
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (arr[i] < 0) q.add(i);
        }

        for (int i = 0; i < n - k + 1; i++) {
            // run for n-k+1 window because a array with n elements has n-k+1 windows
            while (q.size() > 0 && q.peek() < i) q.remove();
            if (q.size() > 0 && q.peek() <= i + k - 1) ans.add(arr[q.peek()]);
            else ans.add(0);
        }

        return ans;
    }
}
