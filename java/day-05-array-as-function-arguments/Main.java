// Day 5 - Array as Function Argument (Java version)
// Array ko method me pass karna - Day 3 (methods) + Day 4 (arrays) ka combo

import java.util.Scanner;
import java.util.Arrays;

public class Main {

    // ============================================
    // 1. ARRAY KO METHOD ME PASS KARNA - Basic
    // Parameter me 'int[] arr' likha - matlab "ek integer array aayega"
    // ============================================

    static void showArray(int[] arr) {
        System.out.println("Array hai: " + Arrays.toString(arr));
    }

    // ============================================
    // 2. METHOD ME ARRAY PAR LOOP CHALANA
    // Traversal bhi method ke andar ho sakta hai
    // ============================================

    static void printElements(int[] arr) {
        for (int element : arr) {
            System.out.println("Element mila: " + element);
        }
    }

    // ============================================
    // 3. ARRAY + NORMAL PARAMETER - Dono ek saath
    // Ek method ko array bhi mil sakta hai, normal value bhi
    // ============================================

    static void printMarks(String studentName, int[] marks) {
        System.out.println(studentName + " ke marks: " + Arrays.toString(marks));
    }

    // ============================================
    // 4. METHOD ARRAY KA RESULT WAPAS DE
    // Ye placement me sabse common pattern hai
    // ============================================

    static int getTotal(int[] numbers) {
        int total = 0;
        for (int num : numbers) {
            total = total + num;
        }
        return total;
    }

    // ============================================
    // 5. DHYAN DO! Array ki COPY nahi jati (Java me bhi!)
    // Method ke andar change karoge to BAHAR wali array me
    // bhi change dikhega (interview question!)
    // ============================================

    static void changeFirst(int[] items) {
        items[0] = 999;   // pehla element change kar diya
        System.out.println("Method ke andar: " + Arrays.toString(items));
    }

    // ============================================
    // 6. SAB KUCH JODKAR - Day 4 + Day 5
    // User se array input lo, phir method ko do
    // ============================================

    public static void main(String[] args) {
        int[] marks = {85, 90, 78, 92};
        showArray(marks);               // array ka naam de do, bas!

        int[] numbers = {10, 20, 30};
        printElements(numbers);

        int[] amitMarks = {80, 85, 90};
        int[] priyaMarks = {75, 95, 88};
        printMarks("Amit", amitMarks);
        printMarks("Priya", priyaMarks);

        int[] prices = {100, 250, 75};
        int result = getTotal(prices);
        System.out.println("Sab prices ka total: " + result);

        int[] myList = {1, 2, 3};
        changeFirst(myList);
        System.out.println("Method ke bahar: " + Arrays.toString(myList));
        // myList ab {999, 2, 3} - bahar bhi change aa gaya!

        Scanner sc = new Scanner(System.in);
        System.out.print("Kitne numbers chahiye? ");
        int n = sc.nextInt();
        int[] userNumbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Number " + (i + 1) + " likho: ");
            userNumbers[i] = sc.nextInt();
        }
        showArray(userNumbers);
        System.out.println("Total: " + getTotal(userNumbers));
        sc.close();
    }
}
