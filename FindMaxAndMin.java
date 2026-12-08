package array;

import java.util.Arrays;

/**
 * Problem: Find the maximum and minimum element in an array in a single pass.
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class FindMaxAndMin {

    public static void findMaxAndMin(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty or null.");
            return;
        }

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Maximum Element: " + max);
        System.out.println("Minimum Element: " + min);
    }

    public static void main(String[] args) {
        int[] numbers = {45, 12, 89, 5, 67, 23};
        findMaxAndMin(numbers);
    }
}