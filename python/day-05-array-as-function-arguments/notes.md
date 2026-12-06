# Day 5 - Array as Function Argument

## Kya seekha?

### Array ko function me pass karna
Function banate time parameter me bas ek naam likho.
Call karte time asli array de do.

Syntax:

```python
def show_array(arr):
    print(arr)

marks = [85, 90, 78]
show_array(marks)   # array function ko de diya
```

### Function me array par loop chalana
```python
def print_elements(arr):
    for element in arr:
        print(element)
```

### Array + normal parameter ek saath
Ek function ko array bhi mil sakta hai, normal value bhi:

```python
def print_marks(student_name, marks):
    print(f"{student_name} ke marks: {marks}")

print_marks("Amit", [80, 85, 90])
```

### Function se result wapas lena
Function array par kaam karke result return kar sakta hai (placement me sabse common pattern):

```python
def get_total(numbers):
    total = 0
    for num in numbers:
        total = total + num
    return total

total = get_total([100, 250, 75])  # 425
```

### Sabse important baat — array ki COPY nahi banti!
Python me array function ko pass karte time uski copy nahi banti,
same array jata hai. Isliye function ke andar change karoge to
bahar wali array me bhi change dikhega.

```python
def add_item(items):
    items.append("banana")

my_list = ["apple"]
add_item(my_list)
print(my_list)  # ['apple', 'banana'] — bahar bhi change aa gaya!
```

Ye interview me poocha jata hai!

### FLOW samjho (Day 3 + Day 4 + Day 5)
1. Array banao (Day 4)
2. Function banao jo array le (Day 3)
3. Call karte time array de do (Day 5)
4. Result lo `return` se (Day 3)

## Galti jo hui / Dhyaan rahe
- Function call karte time argument dena bhool gaya tha — `show_array()` aise bina argument ke call karne se error aata hai ("missing 1 required positional argument")
- Parameter ka naam aur array ka naam same hona zaroori nahi — parameter ka koi bhi naam ho sakta hai (`arr`), call karte time asli array (jaise `marks`) dete hain
- Function ke andar array change karne se bahar bhi change hota hai — pehle laga tha ki copy banegi
