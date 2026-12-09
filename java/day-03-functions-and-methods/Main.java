// Day 3 - Function and Method Syntax with Parameter (Java version)
// Java me function ko 'method' kehte hai - kyunki Java me SAB KUCH class ke andar hota hai

public class Main {

    // ============================================
    // 1. BINA PARAMETER WALA FUNCTION (METHOD)
    // 'void' ka matlab: ye method kuch wapas (return) nahi karta
    // 'static' ka matlab abhi bas itna: bina object banaye call ho jata hai
    // ============================================

    static void greet() {
        System.out.println("Hello! Ye bina parameter wala function hai.");
    }

    // ============================================
    // 2. PARAMETER WALA FUNCTION
    // (String name) matlab: method ko ek text input milega
    // ============================================

    static void greetWithName(String name) {
        System.out.println("Hello " + name + "! Ye parameter wala function hai.");
    }

    // ============================================
    // 3. 2 PARAMETER AUR RETURN WALA FUNCTION
    // 'int' return type matlab: ye method ek number wapas dega
    // ============================================

    static int addNumbers(int a, int b) {
        int result = a + b;
        return result;
    }

    // ============================================
    // 4. MAIN METHOD - program yahin se chalna shuru hota hai
    // Python me code seedha likhte the, Java me main() ke andar
    // ============================================

    public static void main(String[] args) {
        greet();                    // bina parameter wala call
        greetWithName("Rahul");     // "Rahul" argument hai
        greetWithName("Priya");     // dobara use - same method, naya input

        int sumResult = addNumbers(5, 3);
        System.out.println("5 + 3 = " + sumResult);  // Output: 5 + 3 = 8

        // ============================================
        // 5. METHOD + OBJECT - class ke andar wala method
        // Python me 'self' hota tha, Java me object 'new' se banta hai
        // ============================================

        Student student1 = new Student();   // object banana
        student1.introduce("Amit", 20);     // object ke through method call
    }
}

// Ye Student class hai - iska method object banane ke baad hi chalega
// Ek hi file me dusri class likh sakte hai, bas wo 'public' nahi honi chahiye
// (sirf wahi class public ho sakti hai jiska naam file ke naam jaisa hai - Main)
class Student {

    // Ye method static NAHI hai - isliye isko object se hi call kar sakte hai
    // (Python me isme 'self' likhte the, Java me wo chhupa hota hai)
    void introduce(String name, int age) {
        System.out.println("Mera naam " + name + " hai aur meri umar " + age + " saal hai.");
    }
}
