# Day 3 - Function and Method Syntax with Parameter (Java version)

## Pehle Python wali baat yaad karo, phir Java me dekho

Python me: function class ke BAHAR banta tha, method class ke ANDAR.
Java me: **sab kuch class ke andar** hota hai — isliye Java me sab ko **method** kehte hai.

### Syntax

```java
returnType methodName(parameters) {
    // code
    return result;
}
```

- `returnType` — method kya wapas dega: number ke liye `int`, text ke liye `String`, kuch nahi deta to `void`
- `methodName` — tumhara naam
- parameters — input jo method ko milega

### Examples (sab ek saath)

Bina parameter wala method:

```java
static void greet() {
    System.out.println("Hello!");
}
```

Parameter wala method:

```java
static void greetWithName(String name) {
    System.out.println("Hello " + name + "!");
}
```

Return wala method:

```java
static int addNumbers(int a, int b) {
    return a + b;
}

int result = addNumbers(5, 3);  // 8
```

Method + object wala:

```java
class Student {
    void introduce(String name, int age) {
        System.out.println("Mera naam " + name + " hai");
    }
}

Student s = new Student();   // object banana - 'new' lagana zaroori hai
s.introduce("Amit", 20);
```

### Function vs Method - Java me kya fark?
Python wala logic yahan bhi same hai:
- `static` wala method → bina object ke call hota hai (yahi "function" jaisa hai)
- bina `static` wala method → pehle object banao (`new Student()`), phir call karo

### Java me naye rules (Python se difference)
- Return type batana **zaroori** hai — `void` matlab kuch wapas nahi milta
- Har statement ke end me `;` (semicolon)
- Text jodne ke liye `+` use hota hai (Python ke f-string jaisa: `"Hello " + name`)
- Object banane ke liye `new` keyword lagta hai
- Python me `self` likhte the — Java me wo chhupa hota hai, likhna nahi padta

## Galti jo hui / Dhyaan rahe
- Return type likhna bhool gaya tha — Java me `void` / `int` / `String` batana zaroori hai, warna compile hi nahi hota
- `;` lagana bhool gaya tha — har line ke end me semicolon zaroori hai
- Object banate time `new` likhna bhool gaya tha — `Student s = new Student();` aise hota hai
- Method banane ke baad call karna bhool jana — banana aur call karna 2 alag cheez hai (ye Python wale din bhi hui thi 😄)
