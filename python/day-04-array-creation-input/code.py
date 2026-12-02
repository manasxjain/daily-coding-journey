# Day 4 - Array Creation and Array Input
# Python me array ka kaam LIST karti hai

# ============================================
# 1. ARRAY CREATION - Seedha values dekar
# Square bracket [] me values comma se alag likho
# ============================================

marks = [85, 90, 78, 92]
print("Marks array:", marks)

# Index se element nikaalna (index 0 se shuru hota hai)
print("Pehla element:", marks[0])    # 85
print("Aakhri element:", marks[-1])  # 92


# ============================================
# 2. ARRAY CREATION - Khali array, phir add karna
# append() matlab end me jodna
# ============================================

fruits = []
fruits.append("apple")
fruits.append("banana")
fruits.append("mango")
print("Fruits array:", fruits)


# ============================================
# 3. ARRAY INPUT - User se ek-ek karke lena
# Pehle poochho kitne elements, phir loop me lo
# YE PLACEMENT ME SABSE ZYADA USE HOTA HAI
# ============================================

n = int(input("Kitne elements chahiye? "))
numbers = []
for i in range(n):
    value = int(input(f"Element {i + 1} likho: "))
    numbers.append(value)
print("Tumhara array:", numbers)


# ============================================
# 4. ARRAY INPUT - Ek hi line me, space se alag
# split() line ko tod kar words bana deta hai
# ============================================

line = input("Space se alag karke numbers likho: ")
parts = line.split()
numbers2 = []
for x in parts:
    numbers2.append(int(x))
print("Dusra array:", numbers2)


# ============================================
# 5. TRAVERSAL - Array ke har element par loop chalana
# ============================================

total = 0
for num in numbers:
    total = total + num
print("Sab elements ka total:", total)
