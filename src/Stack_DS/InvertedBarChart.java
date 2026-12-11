package Stack_DS;

public class InvertedBarChart {
    public static void main(String[] args) {
        PrintInvertedBarChart(436135);
    }

    //    Time Complexity O(D*M) Auxiliary Space O(D) , where D is no of Digits in num and M is Maximum Digit in the number
    public static void PrintInvertedBarChart(int num) {
        int length = 0, temp = num, maxRow = Integer.MIN_VALUE;
        while (temp != 0) {
            int newMax = temp % 10;
            maxRow = Math.max(newMax, maxRow);
            temp = temp / 10;
            length++;
        }
        int[] digits = new int[length];
        temp = num;
        for (int i = length - 1; i >= 0; i--) {
            int digit = temp % 10;
            digits[i] = digit;
            temp = temp / 10;
        }
        for (int row = 1; row <= maxRow; row++) {
            for (int col = 0; col < length; col++) {
                if (digits[col] >= row) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

    }
}
