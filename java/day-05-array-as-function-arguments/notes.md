# Day 5 - Array as Function Argument (Java version)

## Kya seekha?

### Array ko method me pass karna
Method banate time parameter me `int[] arr` likho (matlab "array aayega").
Call karte time asli array ka naam de do.

Syntax:

```java
static void showArray(int[] arr) {
    System.out.println(Arrays.toString(arr));
}

int[] marks = {85, 90, 78};
showArray(marks);   // array method ko de diya
```

### Method me array par loop chalana
```java
static void printElements(int[] arr) {
    for (int element : arr) {
        System.out.println(element);
    }
}
```

### Array + normal parameter ek saath
Ek method ko array bhi mil sakta hai, normal value bhi:

```java
static void printMarks(String studentName, int[] marks) {
    System.out.println(studentName + " ke marks: " + Arrays.toString(marks));
}

int[] amitMarks = {80, 85, 90};
printMarks("Amit", amitMarks);
```

### Method se result wapas lena
Method array par kaam karke result return karta hai (placement me sabse common pattern):

```java
static int getTotal(int[] numbers) {
    int total = 0;
    for (int num : numbers) {
        total = total + num;
    }
    return total;
}

int total = getTotal(new int[]{100, 250, 75});  // 425
```

### Sabse important baat — array ki COPY nahi banti! (Java me bhi)
Java me array method ko pass karte time uski copy nahi banti,
same array jata hai. Isliye method ke andar change karoge to
bahar wali array me bhi change dikhega.

```java
static void changeFirst(int[] items) {
    items[0] = 999;
}

int[] myList = {1, 2, 3};
changeFirst(myList);
// myList ab {999, 2, 3} — bahar bhi change aa gaya!
```

Ye interview me poocha jata hai!

### FLOW samjho (Day 3 + Day 4 + Day 5)
1. Array banao (Day 4)
2. Method banao jo array le — parameter me `int[]` (Day 3)
3. Call karte time array de do (Day 5)
4. Result lo `return` se (Day 3)

## Galti jo hui / Dhyaan rahe
- Parameter me sirf `arr` likh diya tha — Java me type batana zaroori hai: `int[] arr`
- Method call karte time array dena bhool gaya tha — `showArray()` aise bina argument ke error deta hai
- Parameter ka naam aur array ka naam same hona zaroori nahi — parameter (`arr`) ka koi bhi naam ho sakta hai, call karte time asli array (`marks`) dete hai
- Method ke andar array change karne se bahar bhi change hota hai — pehle laga tha ki copy banegi
