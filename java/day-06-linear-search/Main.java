// Day 6 - Linear Search in Java Array
// Aaj se Java! Pehle Java ke basics (Python se comparison), phir Linear Search

// ============================================
// 1. JAVA KA SETUP - Python me nahi tha, Java me ye zaroori hai
// Java me SAB KUCH class ke andar hota hai
// Rule: file ka naam class ke naam jaisa hi hona chahiye -> Main.java
// ============================================

import java.util.Scanner;  // user se input lene ke liye (Python ke input() jaisa)

public class Main {

    // ============================================
    // 2. LINEAR SEARCH FUNCTION
    // Day 5 me seekha tha: array function ko dena
    // Java me function ko 'method' kehte hain (class ke andar hota hai)
    // 'static' ka matlab abhi bas itna: bina object banaye call ho jata hai
    // ============================================

    public static int linearSearch(int[] arr, int target) {
        // arr = jis array me dhundna hai, target = kya dhundna hai
        // 0 se shuru karke aakhri element tak ek-ek karke dekho
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;  // mil gaya! uski index wapas do
            }
        }
        return -1;  // pura array check kar liya, mila hi nahi (-1 matlab not found)
    }

    // ============================================
    // 3. MAIN METHOD - program yahin se chalna shuru hota hai
    // Python me code seedha likhte the, Java me main() ke andar
    // ============================================

    public static void main(String[] args) {

        // ARRAY CREATION (Day 4 wali feeling, ab Java style me)
        int[] numbers = {85, 90, 78, 92, 60};

        // Array print karna - Python me print(numbers) tha, Java me loop
        System.out.print("Array hai: ");
        for (int num : numbers) {          // Python ke "for num in numbers" jaisa hi
            System.out.print(num + " ");
        }
        System.out.println();

        // USER SE INPUT - Python ka input(), Java ka Scanner
        Scanner sc = new Scanner(System.in);
        System.out.print("Konsa number dhundna hai? ");
        int target = sc.nextInt();         // number ka input lena

        // FUNCTION CALL (Day 5 wali feeling, Java style me)
        int index = linearSearch(numbers, target);

        // RESULT - if/else bilkul Python jaisa, bas () aur {} extra hai
        if (index != -1) {
            System.out.println(target + " mil gaya! Index par: " + index);
        } else {
            System.out.println(target + " array me nahi hai.");
        }

        sc.close();  // Scanner band kar dena achhi aadat hai
    }
}
