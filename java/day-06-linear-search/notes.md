# Day 6 - Linear Search in Java Array

## Aaj se Java! Pehle Python vs Java samjho

| Kaam | Python me | Java me |
|------|-----------|---------|
| Print karna | `print("Hi")` | `System.out.println("Hi");` |
| Input lena | `input()` | `Scanner sc = new Scanner(System.in);` phir `sc.nextInt()` |
| Array (numbers) | `arr = [85, 90]` | `int[] arr = {85, 90};` |
| Length | `len(arr)` | `arr.length` |
| Loop | `for x in arr:` | `for (int x : arr)` |
| Har line ke end me | kuch nahi | `;` (semicolon) **zaroori** |
| Code kahan likhte | seedha file me | class ke andar `main()` method me |

**Important Java rules:**
- Java me sab kuch **class** ke andar hota hai
- File ka naam aur public class ka naam **same** hona chahiye — isliye file ka naam `Main.java`
- Program `main()` method se chalna shuru hota hai
- Har statement ke end me `;` lagana bhoolna mat

## Kya seekha? Linear Search

### Concept
Linear search matlab **ek-ek karke har element ko target se compare karna** — jaise room me koi cheez dhundte waqt ek-ek jagah dekhna. Bas isi liye ise **linear** kehte hai (line me ek ke baad ek).

### Steps
1. Array ke **index 0** se shuru karo
2. Har element ko target se **compare** karo
3. Mil gaya? → uski **index wapas** do (`return i`)
4. Pura array khatam aur nahi mila? → **-1** wapas do (not found ka symbol)

### Code
```java
public static int linearSearch(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) {
            return i;      // mil gaya!
        }
    }
    return -1;             // nahi mila
}
```

### Dry Run (array: {85, 90, 78, 92, 60}, target: 92)

| i | arr[i] | arr[i] == 92? | Kya hua |
|---|--------|---------------|---------|
| 0 | 85 | No | aage badho |
| 1 | 90 | No | aage badho |
| 2 | 78 | No | aage badho |
| 3 | 92 | **Yes!** | `return 3` |

Agar target `50` hota — sab fail, loop ke bahar → `return -1`.

### Best aur Worst case (interview-lite)
- **Best case:** target pehla element ho → 1 check me mil gaya
- **Worst case:** target aakhri ho ya array me na ho → **n checks** (n = array ki length)
- Isi ko hum **O(n) time complexity** kehte hai — jitne elements, utne steps

### Kaise run karein
```
javac Main.java    // compile - Main.class file banegi
java Main          // run
```
Java install nahi hai to OneCompiler ya OnlineGDB jaise online compiler par bhi chala sakte ho.

## Galti jo hui / Dhyaan rahe
- Python wali aadat se `arr.length()` likh aaya tha — Java me `arr.length` hai, **brackets nahi** lagte
- Statement ke end me `;` lagana bhool gaya tha — Java me har line ke end me semicolon zaroori hai
- File ka naam `Search.java` likha tha par class `Main` thi — Java me file name aur public class name same hone chahiye, error aata hai
- `-1` ka matlab samajhna: ye error nahi hai, ye ek **signal** hai ki "element nahi mila"
