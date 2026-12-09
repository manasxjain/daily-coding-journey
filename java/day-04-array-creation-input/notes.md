# Day 4 - Array Creation and Array Input (Java version)

## Kya seekha?

### Array kya hai? (Python wala concept, Java me syntax naya)
Array matlab ek naam ke niche bahut saari values store karna.
Har value ka **index** hota hai jo **0 se shuru** hota hai.

### Array banane ke 2 tarike

1. **Seedha values dekar:**

```java
int[] marks = {85, 90, 78};
```

2. **Pehle size batao, phir value daalo:**

```java
int[] arr = new int[3];   // 3 jagah ka khali array
arr[0] = 10;
arr[1] = 20;
arr[2] = 30;
```

**BADA DIFFERENCE:** Python me `append()` se list badhti thi.
Java me array ka **size FIXED** hota hai — banate time batao kitna bada hoga,
baad me naya element add NAHI kar sakte!

### Array me input lena (placement style)

```java
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();            // kitne elements
int[] arr = new int[n];          // utne size ka array
for (int i = 0; i < n; i++) {
    arr[i] = sc.nextInt();       // ek-ek karke input
}
```

### Array print karna
Python me `print(arr)` tha. Java me 2 tarike:

```java
// Tarika 1: Arrays.toString() - ek line me pura array
System.out.println(Arrays.toString(arr));   // [10, 20, 30]

// Tarika 2: loop se (for-each)
for (int num : arr) {
    System.out.print(num + " ");
}
```

### Traversal - har element par loop
```java
for (int num : arr) {     // Python ke "for num in arr" jaisa hi
    System.out.println(num);
}
```

### Important baatein
- Index **0 se shuru** hota hai — pehla element `arr[0]`
- Aakhri element: `arr[arr.length - 1]` — **Python wala `arr[-1]` Java me chalta hi nahi!**
- Array ka size fixed hota hai — `new int[n]` me n batao pehle
- `arr.length` — brackets NAHI lagte (Python me `len(arr)` tha)
- `Arrays.toString(arr)` se pura array ek line me print hota hai

## Galti jo hui / Dhyaan rahe
- `arr[-1]` likh diya tha Python wali aadat se — Java me negative index nahi chalta, `arr[arr.length - 1]` likho
- `arr.length()` likh aaya tha — Java me `arr.length` hai, brackets nahi
- `append()` dhoondh raha tha — Java array me append jaisa kuch nahi, size fixed hai
- Array print karte time seedha `System.out.println(arr)` likh diya — isse ajeeb sa `@1a2b3c` jaisa kuch print hota hai, `Arrays.toString(arr)` use karo
