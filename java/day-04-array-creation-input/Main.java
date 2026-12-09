// Day 4 - Array Creation and Array Input (Java version)
// Python me list se kaam chal raha tha, Java me asli ARRAY hota hai

import java.util.Scanner;   // user se input lene ke liye
import java.util.Arrays;    // pura array ek jhatke me print karne ke liye

public class Main {

    public static void main(String[] args) {

        // ============================================
        // 1. ARRAY CREATION - Seedha values dekar
        // Python: marks = [85, 90, 78, 92]
        // Java:   int[] marks = {85, 90, 78, 92};
        // ============================================

        int[] marks = {85, 90, 78, 92};

        // Pura array print karna - Arrays.toString() ka kaam
        // (Python me bas print(marks) likh dete the, Java me ye helper use hota hai)
        System.out.println("Marks array: " + Arrays.toString(marks));

        // Index se element nikaalna (index 0 se shuru - bilkul Python jaisa)
        System.out.println("Pehla element: " + marks[0]);
        System.out.println("Aakhri element: " + marks[marks.length - 1]);
        // DHYAN DO: Python me marks[-1] chalta tha, Java me -1 NAHI chalta!
        // Isliye aakhri element ke liye length - 1 likhna padta hai

        // ============================================
        // 2. ARRAY CREATION - Pehle size batao, phir value daalo
        // BADA DIFFERENCE: Python me append() se list badhti thi,
        // Java me array ka SIZE FIXED hota hai - pehle batao kitna bada hoga
        // ============================================

        String[] fruits = new String[3];   // 3 jagah ka khali array
        fruits[0] = "apple";               // index se value daalna
        fruits[1] = "banana";
        fruits[2] = "mango";
        System.out.println("Fruits array: " + Arrays.toString(fruits));
        // Dhyan do: ab 4th fruit add NAHI kar sakte - size fixed hai!

        // ============================================
        // 3. ARRAY INPUT - User se ek-ek karke lena
        // (Python wala same pattern, bas ab Scanner ke saath)
        // YE PLACEMENT ME SABSE ZYADA USE HOTA HAI
        // ============================================

        Scanner sc = new Scanner(System.in);
        System.out.print("Kitne elements chahiye? ");
        int n = sc.nextInt();

        int[] numbers = new int[n];        // n jagah ka array ban gaya
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + " likho: ");
            numbers[i] = sc.nextInt();     // har input array me jata hai
        }

        // ============================================
        // 4. TRAVERSAL - Array ke har element par loop
        // Python ka "for num in numbers" -> Java ka for-each
        // ============================================

        System.out.print("Tumhara array: ");
        for (int num : numbers) {          // for-each: har num ek-ek karke milta hai
            System.out.print(num + " ");
        }
        System.out.println();

        // ============================================
        // 5. Total nikalna - traversal ka use
        // ============================================

        int total = 0;
        for (int num : numbers) {
            total = total + num;
        }
        System.out.println("Sab elements ka total: " + total);

        sc.close();  // Scanner band kar dena achhi aadat hai
    }
}
