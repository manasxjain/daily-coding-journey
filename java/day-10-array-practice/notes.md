# Day 10 - Array Practice: reversedCopy (Day 8 ka challenge)

## Aaj ka plan
Aaj naya topic nahi — **revision + pending challenge** complete kiya.
Day 8 me bola tha: ek method jo naya ulta array banaye, original na badle.
Wo aaj banaya — aur ek naya concept bhi mila: **method se array return karna**.

## Kya seekha?

### Naya concept: method array RETURN kar sakta hai
Ab tak `void` aur `int` dekha tha. Array wapas karne ke liye return type `int[]` likhte hai:

```java
public static int[] reversedCopy(int[] numbers) {
    int[] copy = new int[numbers.length];      // same size ka naya array
    for (int i = 0; i < numbers.length; i++) {
        copy[i] = numbers[numbers.length - 1 - i];   // ulti position se value
    }
    return copy;                               // pura array wapas!
}
```

Call karte waqt result ek variable me pakadna hota hai:

```java
int[] copy = reversedCopy(numbers);
```

### In-place vs Copy — dono ka fark (interview favorite!)

| | `reverse()` (Day 8) | `reversedCopy()` (aaj) |
|---|---|---|
| Kya karta hai | same array ko ulta karta hai | naya ulta array banata hai |
| Original array | **badal jata hai** | **bilkul safe** |
| Return | kuch nahi (`void`) | naya array (`int[]`) |
| Extra memory | nahi (O(1)) | naya array (O(n)) |

### Index ka trick: `numbers[numbers.length - 1 - i]`
- `i = 0` par `numbers[4]` (aakhri) milta hai — copy ke pehle jagah me
- `i` badhte jaate numbers ka ulta order me bhar jata hai
- Test: {1,2,3,4,5} → copy[0]=numbers[4]=5, copy[1]=numbers[3]=4 ...

### Output demo
```
Original:           [1, 2, 3, 4, 5]
In-place reverse:   [5, 4, 3, 2, 1]
Reversed copy:      [1, 2, 3, 4, 5]
Original abhi bhi:  [5, 4, 3, 2, 1]   <- badla nahi!
```

## Galti jo hui / Dhyaan rahe
- Pehle `copy[i] = numbers[i]` likh diya tha — wo to seedha copy karta hai, ulta ke liye `numbers.length - 1 - i` chahiye
- `return copy;` likhna bhool gaya tha — method se array wapas karne ke liye return likhna zaroori hai
- Void aur int[] wale methods ka fark samajh aaya — void sirf kaam karta hai, int[] kuch wapas bhi deta hai

## Kaise run karein
```
javac Main.java
java Main
```
