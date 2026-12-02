# Day 4 - Array Creation and Array Input

## Kya seekha?

### Array kya hai?
Array matlab ek naam ke niche bahut saari values store karna.
Python me array ka kaam **list** karti hai.

Syntax:

```python
arr = [85, 90, 78]
```

- Square bracket `[]` me values comma se alag likhte hain
- Har value ka ek **index** hota hai — jo **0 se shuru** hota hai
- Pehla element `arr[0]`, aakhri element `arr[-1]`

### Array banane ke 2 tarike
1. **Seedha values dekar:** `marks = [85, 90, 78]`
2. **Khali bana ke add karte jana:** `arr = []` phir `arr.append(value)`

### Array me input lena (placement style)
Pehle poochho kitne elements (n), phir loop me ek-ek karke input lo:

```python
n = int(input("Kitne elements? "))
arr = []
for i in range(n):
    value = int(input())
    arr.append(value)
```

### Ek line me input (shortcut)
`split()` ek line ko space se tod kar chhote parts bana deta hai:

```python
line = input()
parts = line.split()
arr = []
for x in parts:
    arr.append(int(x))
```

### Traversal - har element par loop
```python
for num in arr:
    print(num)
```

### Important baatein
- `input()` hamesha **string** deta hai — number chahiye to `int()` lagana zaroori hai
- Naya element jodne ke liye `append()` use hota hai
- `for num in arr:` chalane par har element ek-ek karke milta hai

## Galti jo hui / Dhyaan rahe
- `input()` ke aage `int()` likhna bhool gaya tha — input hamesha string milta hai, aur string + number mila kar add karne se error aata hai
- `append` ki jagah seedha `arr[i] = value` likhne ki koshish ki — khali array me index se kuch nahi jata, `append()` hi use karo
