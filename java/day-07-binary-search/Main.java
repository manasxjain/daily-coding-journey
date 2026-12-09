// Day 7 - Binary Search in Java Array
// ============================================
// YE CODE MANAS NE KHUD LIKHA HAI! (pehla khud likha code)
// Maine jo changes kiye, notes.md me sab likha hai:
// 1. Class ka naam H_binary -> Main (repo convention: file Main.java)
// 2. Method ka naam binarysearch -> binarySearch (Java naming rule: camelCase)
// 3. number -> numbers (plural naam achha lagta hai array ke liye)
// 4. Comments jode aur 2 extra demo test jode
// LOGIC bilkul wahi hai jo Manas ne likha - jo sahi tha!
// ============================================

import java.util.Scanner;

public class Main {

    // ============================================
    // BINARY SEARCH - sorted array me FAST dhundna
    // RULE: array SORTED hona hi chahiye (chhota se bada)
    // Idea: har step me beech ka element dekho,
    //       aadha array reject kar do!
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

        // Manas ka original test - key = 16
        int key = 16;
        System.out.println("the index at number : " + binarySearch(numbers, key));

        // Extra demo: milne aur na milne ke cases
        int[] testKeys = {2, 20, 5};       // pehla, aakhri, aur jo hai hi nahi
        for (int k : testKeys) {
            int index = binarySearch(numbers, k);
            if (index != -1) {
                System.out.println(k + " mil gaya! Index par: " + index);
            } else {
                System.out.println(k + " array me nahi hai.");
            }
        }

        // User apni key dhundhna chahta hai? Scanner se lo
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
