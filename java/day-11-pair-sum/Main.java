// Day 11 - Pair Sum (Day 9 ke pairs ka challenge)
// Array me wo pairs dhundo jinka sum TARGET ke barabar ho
// Same nested loop, bas ek if condition jodni thi
// NAYA CONCEPT: boolean flag - "kuch mila ya nahi" yaad rakhne wala switch

import java.util.Scanner;

public class Main {

    // ============================================
    // PAIR SUM - har pair ka sum target se check karo
    // Day 9 wala printPairs hi hai, par print ki jagah
    // condition: numbers[i] + numbers[j] == target
    // ============================================

    public static void pairSum(int[] numbers, int target) {
        boolean found = false;   // flag: abhi tak kuch nahi mila

        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("(" + numbers[i] + "," + numbers[j] + ")");
                    found = true;   // mil gaya! switch on kar do
                }
            }
        }

        // flag abhi bhi off hai = pura array check kiya, kuch nahi mila
        if (!found) {
            System.out.println("Koi pair nahi mila jiska sum " + target + " ho.");
        }
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 6, 8, 10};

        System.out.println("Target 12 ke pairs:");
        pairSum(numbers, 12);   // expect: (2,10) aur (4,8)

        System.out.println();
        System.out.println("Target 100 ke pairs:");
        pairSum(numbers, 100);  // expect: koi pair nahi wala message

        // User se bhi check karte hai
        Scanner sc = new Scanner(System.in);
        System.out.print("Kitne numbers? ");
        int n = sc.nextInt();
        int[] userNumbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Number " + (i + 1) + " likho: ");
            userNumbers[i] = sc.nextInt();
        }
        System.out.print("Target kya hai? ");
        int target = sc.nextInt();
        System.out.println("Target " + target + " ke pairs:");
        pairSum(userNumbers, target);
        sc.close();
    }
}
