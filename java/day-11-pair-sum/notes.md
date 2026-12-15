# Day 11 - Pair Sum (Day 9 ke pairs ka challenge)

## Aaj ka plan
Revision day — Day 9 ka pending challenge complete kiya:
array me wo **pairs dhundo jinka sum target ke barabar ho**.
Naya nahi tha, bas pairs wale nested loop par ek `if` jodni thi.

## Kya seekha?

### Concept
Day 9 me SAB pairs print kar rahe the. Aaj sirf wo pairs jinka
`numbers[i] + numbers[j] == target`. Matlab same loop, naya condition.

```java
public static void pairSum(int[] numbers, int target) {
    boolean found = false;

    for (int i = 0; i < numbers.length; i++) {
        for (int j = i + 1; j < numbers.length; j++) {
            if (numbers[i] + numbers[j] == target) {
                System.out.println("(" + numbers[i] + "," + numbers[j] + ")");
                found = true;
            }
        }
    }

    if (!found) {
        System.out.println("Koi pair nahi mila jiska sum " + target + " ho.");
    }
}
```

### NAYA CONCEPT: Boolean flag (switch wala idea)
`boolean` sirf 2 values rakh sakta hai: `true` ya `false`.

Pattern samjho (ye har jagah kaam aayega):
1. Shuru me `found = false` — "abhi tak kuch nahi mila"
2. Jahan bhi mil jaye — `found = true` (switch on)
3. End me check karo — agar abhi bhi `false` hai matlab KUCH mila hi nahi

`!found` padho: "found NAHI hai" ( `!` matlab ulta/not).

### Dry Run (array: {2,4,6,8,10}, target: 12)

| i | j | numbers[i]+numbers[j] | 12 ke barabar? |
|---|---|----------------------|----------------|
| 0 (2) | 1,2,3,4 | 6, 8, 10, 12 | (2,10) MILA ✅ |
| 1 (4) | 2,3,4 | 10, 12, 14 | (4,8) MILA ✅ |
| 2 (6) | 3,4 | 14, 16 | — |
| 3 (8) | 4 | 18 | — |
| 4 (10) | koi nahi | — | — |

Output: (2,10) aur (4,8)

### (6,6) ka trap — samjha?
6 + 6 = 12 hota hai, par (6,6) print kyu nahi hua?
Kyunki `j` hamesha `i + 1` se shuru hota hai — same element khud se
pair nahi ban sakta. `j = i+1` wali aadat ne yahan bhi bacha liya!

### Interview connection
Ye classic **"Two Sum"** question hai — sabse famous easy interview question!
Ye wala tarika **brute force** hai, time **O(n²)**. Aage jaake HashMap seekhoge
to iska O(n) wala smart tarika bhi milega — tab ye comparison aur bhi dhamakedar lagega.

## Galti jo hui / Dhyaan rahe
- `found = true` likhna bhool gaya tha — phir kabhi bhi "koi pair nahi" message aa jata chahe pair mil jaye
- `boolean` ka `!` (not) pehli baar dekha — `!found` matlab "found false hai"
- Pehle laga ki (6,6) bhi print hoga — `j = i+1` ne bacha liya, same element khud se pair nahi banta

## Kaise run karein
```
javac Main.java
java Main
```
