# Day 8 - Reverse an Array (Two-Pointer Technique)

## Aaj bhi code MANAS NE KHUD LIKHA! (lagataar dusra din) 🎉

## Kya seekha?

### Two-Pointer Technique
Array ke **dono kono** (corners) se ek-ek pointer shuru karo:
- `first = 0` (left se)
- `last = length - 1` (right se)
- Dono ki values **swap** karo, phir `first++`, `last--`
- Jab tak dono milte na aaye (`first <= last`)

```
{1,2,3,4,5,6,7,8,9,10}
 ^f                   ^l   -> swap 1 aur 10
   ^f               ^l     -> swap 2 aur 9
   ... (aise hi chalta rahe)
     ^f   ^l               -> swap 5 aur 6
      mil gaye! HO GAYA KAAM
```

### Code (Manas ka likha, polished)
```java
public static void reverse(int[] numbers) {
    int first = 0;
    int last = numbers.length - 1;

    while (first <= last) {
        int temp = numbers[first];      // swap ke liye temp
        numbers[first] = numbers[last];
        numbers[last] = temp;

        first++;
        last--;
    }
}
```

### Dry Run (array: {1,2,3,4,5,6,7,8,9,10})

| Swap | first | last | kya swap hua |
|------|-------|------|--------------|
| 1 | 0 | 9 | 1 <-> 10 |
| 2 | 1 | 8 | 2 <-> 9 |
| 3 | 2 | 7 | 3 <-> 8 |
| 4 | 3 | 6 | 4 <-> 7 |
| 5 | 4 | 5 | 5 <-> 6 |
| — | 5 | 4 | first > last → loop khatam |

10 elements ke liye sirf **5 swaps** = n/2!

### Interview words (aaj ke naye terms!)
- **Two-pointer technique** — dono kono se aana (ye naam bolo to sunte hai interviewer)
- **In-place** — koi extra array nahi banaya, same array me badla
- **Time: O(n)** (asal me n/2 swaps, par O(n) hi ginte hai), **Space: O(1)** — interview me yahi poochte hai

### Aaj ka SELF-DISCOVERY (sabse valuable!)
Manas ne khud pakda: **void method ko `+` se print me nahi jod sakte!**
```java
System.out.println("..." + reverse(number));  // ❌ ERROR - void hai, kuch wapas nahi deta
```
2 solution:
1. Pehle `reverse(number)` call karo, phir array ko `Arrays.toString()` se print karo
2. Method ko `void` ki jagah `int[]` return wala bana do (par in-place me zaroori nahi)

### Java vs Python: Swap
Python me temp ki zaroorat nahi thi:
```python
arr[first], arr[last] = arr[last], arr[first]   # Python magic!
```
Java me **temp variable** chahiye hota hai — ek value dusri jagah jane se
pehle kahin to rukni padegi:
```java
int temp = numbers[first];
numbers[first] = numbers[last];
numbers[last] = temp;
```

### Clean code ka rule: EK METHOD = EK KAAM
Pehle reverse() me swap + print dono ho rahe the. Kaam ho raha tha,
par achha design ye hai: reverse() sirf reverse kare, print main() kare.
Aise code test karna aur padhna dono aasan ho jata hai.

## Galti jo hui / Dhyaan rahe
- reverse() ke andar print bhi likh diya tha — chal raha tha, par ek method = ek kaam wala rule better hai
- void method ko print me jodne ki koshish ki — khud hi pakda aur khud hi solution bhi likha (Arrays.toString)! 🏆
- Class ka naam `I_reverse` tha — PascalCase rule: `Main` (file ke naam ke hisaab se)
- Odd length array me middle element apni jagah rehta hai — `first <= last` wali shart isko khud handle kar leti hai, kuch karna nahi padta

## Kaise run karein
```
javac Main.java
java Main
```
