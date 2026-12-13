// Day 10 - Array Practice: reversedCopy
// Aaj revision day - Day 8 ke challenge ka solution:
// ek method jo NAYA ulta array bana kar return kare, original ko na chhede
// NAYA CONCEPT: method array RETURN kar sakta hai - return type 'int[]' hota hai

import java.util.Scanner;
import java.util.Arrays;

public class Main {

    // ============================================
    // REVERSED COPY - original bilkul safe rehta hai
    // Same size ka NAYA array banao, values ulti order me daalo
    // 'int[]' return type matlab: ye method ek array wapas dega
    // ============================================

    public static int[] reversedCopy(int[] numbers) {
        int[] copy = new int[numbers.length];   // same size ka khali naya array
        for (int i = 0; i < numbers.length; i++) {
            copy[i] = numbers[numbers.length - 1 - i];   // ulti position se uthao
        }
        return copy;   // naya array wapas
    }

    // Day 8 wala in-place reverse - same array ko hi badal deta hai
    public static void reverse(int[] numbers) {
        int first = 0;
        int last = numbers.length - 1;

        while (first <= last) {
            int temp = numbers[first];
            numbers[first] = numbers[last];
            numbers[last] = temp;

            first++;
            last--;
        }
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("Original:           " + Arrays.toString(numbers));

        // In-place reverse - original hi ulti ho gayi (Day 5 wala concept!)
        reverse(numbers);
        System.out.println("In-place reverse:   " + Arrays.toString(numbers));

        // reversedCopy - NAYA array milta hai, original ko chhua tak nahi
        int[] copy = reversedCopy(numbers);
        System.out.println("Reversed copy:      " + Arrays.toString(copy));
        System.out.println("Original abhi bhi:  " + Arrays.toString(numbers) + "   <- badla nahi!");

        // User se bhi check karte hai (Day 4 wala input pattern)
        Scanner sc = new Scanner(System.in);
        System.out.print("Kitne numbers? ");
        int n = sc.nextInt();
        int[] userNumbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Number " + (i + 1) + " likho: ");
            userNumbers[i] = sc.nextInt();
        }
        System.out.println("Tumhara:        " + Arrays.toString(userNumbers));
        System.out.println("Reversed copy:  " + Arrays.toString(reversedCopy(userNumbers)));
        System.out.println("Original:       " + Arrays.toString(userNumbers));
        sc.close();
    }
}
