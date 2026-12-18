# Day 12 - Subarrays in Array

## Kya seekha?

### Subarray kya hota hai?
Array ka **lagataar (continuous) tukda**. Beech ka element chhut nahi sakta.
`(2,4,6)` subarray hai, `(2,6)` NAHI — kyunki beech ka 4 gayab hai!

{2,4,6,8,10} ki subarrays: (2) (2,4) (2,4,6) (2,4,6,8) (2,4,6,8,10) ...

### Pairs vs Subarrays (Day 9 vs Day 12)

| | Pairs | Subarrays |
|---|---|---|
| Inner loop shuru | j = i + 1 | end = start |
| Khud se joda? | Nahi banta | Khud bhi khud ka subarray hai |
| Total | n(n-1)/2 = 10 | n(n+1)/2 = 15 |

### Code
```java
public static void printSubarrays(int[] numbers) {
    int total = 0;
    for (int start = 0; start < numbers.length; start++) {
        for (int end = start; end < numbers.length; end++) {
            System.out.print("(");
            for (int k = start; k <= end; k++) {
                System.out.print(numbers[k]);
                if (k != end) {
                    System.out.print(",");
                }
            }
            System.out.print(") ");
            total++;
        }
        System.out.println();
    }
    System.out.println("Total subarrays: " + total);
}
```

### Dry Run (array: {2,4,6,8,10})

| start | Subarrays bane | Count |
|-------|----------------|-------|
| 0 (2) | (2) (2,4) (2,4,6) (2,4,6,8) (2,4,6,8,10) | 5 |
| 1 (4) | (4) (4,6) (4,6,8) (4,6,8,10) | 4 |
| 2 (6) | (6) (6,8) (6,8,10) | 3 |
| 3 (8) | (8) (8,10) | 2 |
| 4 (10) | (10) | 1 |

5 + 4 + 3 + 2 + 1 = **15** subarrays

### Teen loops?! (triple nested loop)
1. **start loop** — subarray kahan se shuru hoga
2. **end loop** — kahan tak jayega
3. **k loop** — start se end tak elements print karta hai

Total subarrays = n(n+1)/2 — 5 elements ke 15! Time complexity: O(n³)

### Interview connection
Subarrays DSA ke sabse bade topic ka gate hai — agla step hoga
"har subarray ka SUM nikalo" (usme k loop me total += numbers[k] hi
likhna hai), aur aage Kadane's Algorithm. Sab isi pattern par khada hai!

## Galti jo hui / Dhyaan rahe
- end = start se shuru karna bhool kar j = i+1 likh diya tha — single element wali subarrays (2), (4)... print hi nahi hoti
- aakhri element ke baad bhi comma print ho raha tha — if (k != end) wali check se solve hua
- 3 loop ka structure pehle ajeeb laga — par har loop ka ek kaam hai: start, end, print

## Kaise run karein
```
javac Main.java
java Main
```
