# Day 9 - Pairs in Array

## Kya seekha?

### Pair kya hota hai?
Array ke 2 elements ka joda. Har element ko uske **baad** wale sab elements ke
saath pair karna — par har joda sirf **ek baar**.

`{2,4,6,8,10}` ke pairs: (2,4) (2,6) (2,8) (2,10) | (4,6) (4,8) (4,10) | (6,8) (6,10) | (8,10)

### Nested loop — pairs ka engine
- **Outer loop (i):** har element ko ek-ek karke uthata hai (`curr = numbers[i]`)
- **Inner loop (j):** `i` ke **baad** wale elements se pair banata hai

```java
public static void printPairs(int[] numbers) {
    for (int i = 0; i < numbers.length; i++) {
        int curr = numbers[i];
        for (int j = i + 1; j < numbers.length; j++) {
            System.out.print("(" + curr + "," + numbers[j] + ") ");
        }
        System.out.println();
    }
}
```

### Sabse important baat: j = i + 1 kyun?
Inner loop `j = i + 1` se shuru hota hai, `0` se nahi!
- Isliye (2,4) banta hai par **(4,2) kabhi nahi banta** — koi pair repeat nahi hota
- Agar `j = 0` se shuru karte to har pair 2 baar (ulta-bara) print hota

### Dry Run (array: {2,4,6,8,10})

| i (curr) | j ki values | Pairs bane | Count |
|----------|-------------|------------|-------|
| 0 (2) | 1, 2, 3, 4 | (2,4) (2,6) (2,8) (2,10) | 4 |
| 1 (4) | 2, 3, 4 | (4,6) (4,8) (4,10) | 3 |
| 2 (6) | 3, 4 | (6,8) (6,10) | 2 |
| 3 (8) | 4 | (8,10) | 1 |
| 4 (10) | koi nahi (j = 5 = length) | — | 0 |

### Total pairs ka formula (interview favorite!)
4 + 3 + 2 + 1 + 0 = **10** pairs

```
n elements ke total pairs = n(n-1)/2
5 elements -> 5*4/2 = 10 pairs
```

### Time complexity: O(n²)
Nested loop me har element ke liye andar wala loop chalta hai —
isliye pairs wale questions me time **O(n²)** hota hai.
5 elements = 10 pairs, par 1000 elements = ~5 lakh pairs! Isi ko
"nested loop mehnaat mehnga padta hai" bolte hai 😄

### EK METHOD = EK KAAM rule update
Day 8 me reverse() se print nikala tha, kyunki uska kaam sirf reverse karna tha.
Aaj printPairs() me print ANDAR hai — aur ye sahi hai! Kyunki is method ka
kaam HI printing hai. Rule ye hai: method ka naam batata hai uska ek kaam.

## Galti jo hui / Dhyaan rahe
- Class ka naam `J_pair` likha tha — PascalCase rule: `Main` (file ke naam ke hisaab se)
- `System.out.println("")` likha tha — bas `System.out.println()` kaafi hai, khali line ke liye
- Pairs ke beech space nahi thi, sab chipke hue print ho rahe the — `") "` me space dena chahiye
- Inner loop `j = i+1` likhna bhoolne par har pair double print hota hai — try karke dekho, samajh aajayega

## Kaise run karein
```
javac Main.java
java Main
```
