// Day 7 - Binary Search in Java Array
// Sorted array me element aadha-aadha karke dhundna
// Har step me beech ka element dekho aur aadha array reject kar do!

import java.util.Scanner;

public class Main {

    // ============================================
    // BINARY SEARCH - sorted array me FAST dhundna
    // RULE: array SORTED hona hi chahiye (chhota se bada)
    // ============================================

    public static int binarySearch(int[] numbers, int key) {
        int start = 0;
        int end = numbers.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;   // beech ka index

            // comparison - 3 possible cases
            if (numbers[mid] == key) {
                return mid;                // mil gaya! index wapas do
            }
            if (numbers[mid] < key) {
                start = mid + 1;           // key badi hai -> LEFT aadha chhodo
            } else {
                end = mid - 1;             // key chhoti hai -> RIGHT aadha chhodo
            }
        }
        return -1;                         // pura check kar liya, mila hi nahi
    }

    public static void main(String[] args) {
        // SORTED array (binary search ki sharait!)
        int[] numbers = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};

        // Test: key = 16
        int key = 16;
        System.out.println("the index at number : " + binarySearch(numbers, key));

        // Extra check: pehla element, aakhri element aur jo hai hi nahi
        int[] testKeys = {2, 20, 5};
        for (int k : testKeys) {
            int index = binarySearch(numbers, k);
            if (index != -1) {
                System.out.println(k + " mil gaya! Index par: " + index);
            } else {
                System.out.println(k + " array me nahi hai.");
            }
        }

        // User se key lekar bhi check
        Scanner sc = new Scanner(System.in);
        System.out.print("Apni key likho (2 se 20 tak even number): ");
        int userKey = sc.nextInt();
        int userIndex = binarySearch(numbers, userKey);
        if (userIndex != -1) {
            System.out.println(userKey + " mil gaya! Index par: " + userIndex);
        } else {
            System.out.println(userKey + " array me nahi hai.");
        }
        sc.close();
    }
}
