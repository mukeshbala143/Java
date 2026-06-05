// 2. Move All Zeros to End
// A data processing system stores valid entries as non-zero values and invalid entries as zeros.
// Rearrange the array such that all invalid entries appear at the end while maintaining the order of
// valid entries.
// Input:
// 6
// 1 0 2 0 4 5
// Output:
// 1 2 4 5 0 0

import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        moveZerosToEnd(arr);
        System.out.println("Final Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    private static void moveZerosToEnd(int[] arr) {
        int nonZeroIndex = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[nonZeroIndex++] = arr[i];
            }
        }
        while (nonZeroIndex < arr.length) {
            arr[nonZeroIndex++] = 0;
        }
    }
}