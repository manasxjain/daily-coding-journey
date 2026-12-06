# Day 5 - Array as Function Argument
# Array ko function ko dena (pass karna) seekhenge

# ============================================
# 1. ARRAY KO FUNCTION ME PASS KARNA - Basic
# Function ke parameter me array ka naam likho,
# call karte time asli array de do
# ============================================

def show_array(arr):
    print("Array hai:", arr)

marks = [85, 90, 78, 92]
show_array(marks)  # marks array function ko de diya


# ============================================
# 2. FUNCTION ME ARRAY PAR LOOP CHALANA
# Traversal bhi function ke andar ho sakta hai
# ============================================

def print_elements(arr):
    for element in arr:
        print("Element mila:", element)

fruits = ["apple", "banana", "mango"]
print_elements(fruits)


# ============================================
# 3. ARRAY + NORMAL PARAMETER - Dono ek saath
# Ek function ko array bhi mil sakta hai, normal value bhi
# ============================================

def print_marks(student_name, marks):
    print(f"{student_name} ke marks: {marks}")

print_marks("Amit", [80, 85, 90])
print_marks("Priya", [75, 95, 88])


# ============================================
# 4. FUNCTION ARRAY KA RESULT WAPAS DE
# Ye placement me sabse common pattern hai
# ============================================

def get_total(numbers):
    total = 0
    for num in numbers:
        total = total + num
    return total

prices = [100, 250, 75]
result = get_total(prices)
print("Sab prices ka total:", result)


# ============================================
# 5. DHYAN DO! Array ki COPY nahi jati
# Function ke andar change karoge to BAHAR wali
# array me bhi change dikhega (interview question!)
# ============================================

def add_item(items):
    items.append("banana")
    print("Function ke andar:", items)

my_list = ["apple", "mango"]
add_item(my_list)
print("Function ke bahar:", my_list)  # banana yahan bhi aa gaya!


# ============================================
# 6. SAB KUCH JODKAR - Day 4 + Day 5
# User se array input lo, phir function ko do
# ============================================

n = int(input("Kitne numbers chahiye? "))
user_numbers = []
for i in range(n):
    value = int(input(f"Number {i + 1} likho: "))
    user_numbers.append(value)

show_array(user_numbers)
print("Total:", get_total(user_numbers))
