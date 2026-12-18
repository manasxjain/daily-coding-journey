// Day 12 - Subarrays in Array
// Lagataar (continuous) elements ke saare tukde print karna
// Day 9 wale pairs ka hi bhai - bas loop ki shart alag!

import java.util.Scanner;

public class Main {

    // ============================================
    // SUBARRAYS - start aur end ke beech ka lagataar tukda
    // pairs me j = i+1 se shuru hota tha (khud se pair nahi)
    // yahan end = start se shuru hota hai (khud bhi khud ka subarray hai)
    // ============================================

    public static void printSubarrays(int[] numbers) {
        int total = 0;

        for (int start = 0; start < numbers.length; start++) {
            for (int end = start; end < numbers.length; end++) {
                // start se end tak ke elements print karo
                System.out.print("(");
                for (int k = start; k <= end; k++) {
                    System.out.print(numbers[k]);
                    if (k != end) {
                        System.out.print(",");   // aakhri element ke baad comma nahi
                    }
                }
                System.out.print(") ");
                total++;
            }
            System.out.println();   // ek start ki saari subarrays khatam
        }

        System.out.println("Total subarrays: " + total);
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 6, 8, 10};

        System.out.println("Sab subarrays:");
        printSubarrays(numbers);

        // User se bhi check karte hai (Day 4 wala input pattern)
        Scanner sc = new Scanner(System.in);
        System.out.print("Kitne numbers? ");
        int n = sc.nextInt();
        int[] userNumbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Number " + (i + 1) + " likho: ");
            userNumbers[i] = sc.nextInt();
        }
        System.out.println("Tumhare numbers ke subarrays:");
        printSubarrays(userNumbers);
        sc.close();
    }
}
