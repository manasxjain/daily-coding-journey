# Day 7 - Binary Search in Java Array

## Aaj ka special: YE CODE MANAS NE KHUD LIKHA! 🎉
Pehla code jo guide ke bina khud likha — aur **pehli baar me sahi**!

## Kya seekha?

### Binary Search kya hai?
Sorted array me element **aadha-aadha karke** dhundna.
Har step me beech (middle) ka element dekho — aur **aadha array reject** kar do.

**Real life example:** Dictionary me word dhundna — kabhi page 1 se ek-ek karke nahi dhundte, beech me khulte hai aur aage/peeche decide karte hai. Wahi binary search hai!

### RULE #1 (sabse zaroori)
Binary search me array **SORTED** hona zaroori hai (chhota se bada).
Unsorted array par binary search **galat jawab** dega — ye bhoolna sabse common galti hai!

### Steps
1. `start = 0`, `end = length - 1`
2. `mid = (start + end) / 2`
3. `numbers[mid] == key` → mil gaya, `return mid`
4. `numbers[mid] < key` → key RIGHT me hai → `start = mid + 1`
5. `numbers[mid] > key` → key LEFT me hai → `end = mid - 1`
6. `start > end` ho gaya → element nahi hai → `return -1`

### Code (Manas ka likha, polished version)
```java
public static int binarySearch(int[] numbers, int key) {
    int start = 0;
    int end = numbers.length - 1;

    while (start <= end) {
        int mid = (start + end) / 2;
        if (numbers[mid] == key) {
            return mid;
        }
        if (numbers[mid] < key) {
            start = mid + 1;
        } else {
            end = mid - 1;
        }
    }
    return -1;
}
```

### Dry Run (array: {2,4,6,8,10,12,14,16,18,20}, key: 16)

| Step | start | end | mid | numbers[mid] | Decision |
|------|-------|-----|-----|--------------|----------|
| 1 | 0 | 9 | 4 | 10 | 10 < 16 → start = 5 |
| 2 | 5 | 9 | 7 | 16 | **MIL GAYA → return 7** |

Sirf 2 steps! Linear search me 8 checks lagte.

### Linear vs Binary (interview favorite!)

| | Linear Search | Binary Search |
|---|---|---|
| Sorted array chahiye? | Nahi | **Haan, zaroori** |
| 10 elements me worst | 10 checks | 4 checks |
| 10 lakh elements me worst | 10,00,000 checks | **sirf 20 checks** |
| Time complexity | O(n) | **O(log n)** |

### Aaj ke Java naming rules (code review me seekhe)
- **Class ka naam:** PascalCase — har bada letter, underscore nahi. `H_binary` ❌ → `BinarySearch` ✅
- **Method/variable ka naam:** camelCase — pehla chhota. `binarysearch` ❌ → `binarySearch` ✅
- Array variable plural me rakhna achha: `number` ❌ → `numbers` ✅
- File ka naam = public class ka naam — `BinarySearch` class → `BinarySearch.java` file

### Pro tip (interview bonus): mid ka overflow
`mid = (start + end) / 2` chhoti arrays me theek hai, par BAHUT bade arrays me
`start + end` int ki limit (≈2.1 billion) cross kar sakta hai — negative number ban jayega!
Interview me bologe to safe version: `mid = start + (end - start) / 2`

## Galti jo hui / Dhyaan rahe
- Class ka naam `H_binary` likha tha — Java me class PascalCase me hota hai, underscore nahi
- Method ka naam `binarysearch` likha tha — camelCase chalta hai: `binarySearch`
- Ek jagah extra blank lines thi — clean code padhne me aasan lagta hai, achhi habit hai saaf rakhna
- Yaad rakhna: `mid = (start + end) / 2` — start aur end dono `while` ke andar har baar update hote hai, bahar nikalna hota to galat jawab aata

## Kaise run karein
```
javac Main.java
java Main
```
