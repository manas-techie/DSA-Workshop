package Practice.Array_ArrayList.AssigmentArrays;

import java.util.ArrayList;
import java.util.Arrays;

public class DuplicateElements {
    // This is not optimal is having time complexity of O(nlogn)
    public static ArrayList<Integer> DuplicateEle(int[] arr) {
        Arrays.sort(arr); //nlogn
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                // add only if ans array is empty or the element is not already in the array
                if (result.isEmpty() || result.get(result.size() - 1) != arr[i]) {
                    result.add(arr[i]);
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 5, 2, 4, 4, 6, 5, 2, 7, 2, 6, 8, 3, 5};
        ArrayList<Integer> result = DuplicateEle(arr);
        System.out.println(result);
    }
}
