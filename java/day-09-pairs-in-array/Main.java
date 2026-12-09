// Day 9 - Pairs in Array
// Har element ke saath uske BAAD wale sab elements ka pair banana
// Nested loop ka pehla real use!

import java.util.Scanner;

public class Main {

    // ============================================
    // PAIRS - outer loop har element ko uthata hai (curr)
    // inner loop uske BAAD wale elements se pair banata hai
    // j = i+1 se shuru isliye: (2,4) banta hai, (4,2) kabhi nahi
    // (print method ke andar hi theek hai - iska kaam HI printing hai)
    // ============================================

    public static void printPairs(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            int curr = numbers[i];
            for (int j = i + 1; j < numbers.length; j++) {
                System.out.print("(" + curr + "," + numbers[j] + ") ");
            }
            System.out.println();   // ek element ke saare pairs khatam, agli line
        }
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 6, 8, 10};

        System.out.println("Sab pairs:");
        printPairs(numbers);

        // Bonus: user ke apne numbers ke pairs (Day 4 wala input pattern)
        Scanner sc = new Scanner(System.in);
        System.out.print("Kitne numbers? ");
        int n = sc.nextInt();
        int[] userNumbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Number " + (i + 1) + " likho: ");
            userNumbers[i] = sc.nextInt();
        }
        System.out.println("Tumhare numbers ke pairs:");
        printPairs(userNumbers);
        sc.close();
    }
}
