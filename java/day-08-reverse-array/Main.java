// Day 8 - Reverse an Array (Two-Pointer Technique)
// ============================================
// YE CODE BHI MANAS NE KHUD LIKHA HAI! (lagataar dusra din)
// Maine jo changes kiye:
// 1. Class ka naam I_reverse -> Main (repo convention + PascalCase rule)
// 2. number -> numbers (plural)
// 3. PRINT ko reverse() se NIKALA - reverse sirf reverse kare,
//    print main me Arrays.toString() se hoga (ek method = ek kaam)
// 4. Scanner se user input bhi add kiya
// LOGIC bilkul wahi - two-pointer swap, jo pehli baar me sahi tha!
// ============================================

import java.util.Scanner;
import java.util.Arrays;

public class Main {

    // ============================================
    // TWO-POINTER TECHNIQUE (interview me ye naam bolna!)
    // first left se shuru, last right se shuru
    // dono ko swap karte-jate milne ke point tak
    // 'in-place' matlab: koi EXTRA array nahi banaya,
    // same array me hi badal diya (interview word!)
    // ============================================

    public static void reverse(int[] numbers) {
        int first = 0;
        int last = numbers.length - 1;

        while (first <= last) {
            // Swap ke liye temp chahiye (Python me nahi chahiye tha!)
            // Python me: numbers[first], numbers[last] = numbers[last], numbers[first]
            int temp = numbers[first];
            numbers[first] = numbers[last];
            numbers[last] = temp;

            first++;   // left wala aage badho
            last--;    // right wala peeche badho
        }
        // DHYAN: yahan se print hata diya - method ka ek hi kaam hona chahiye
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("Pehle:            " + Arrays.toString(numbers));

        reverse(numbers);   // ab same array ulti ho gayi hai!

        // Manas ne khud comment me likha tha: void method '+' se
        // print me nahi jata, isliye Arrays.toString() use karo
        System.out.println("Reverse:          " + Arrays.toString(numbers));

        // Bonus: user se bhi le ke karte hai (Day 4 wala input pattern)
        Scanner sc = new Scanner(System.in);
        System.out.print("Kitne numbers? ");
        int n = sc.nextInt();
        int[] userNumbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Number " + (i + 1) + " likho: ");
            userNumbers[i] = sc.nextInt();
        }
        reverse(userNumbers);
        System.out.println("Tumhara reversed: " + Arrays.toString(userNumbers));
        sc.close();
    }
}
