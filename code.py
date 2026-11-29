# Day 3 - Function and Method Syntax with Parameter
# Python me Function vs Method

# ============================================
# 1. FUNCTION - Bina Parameter ke
# Function class ke BAHAR banta hai
# ============================================

def greet():
    print("Hello! Ye bina parameter wala function hai.")

greet()  # Function ko call karna


# ============================================
# 2. FUNCTION - Parameter ke saath
# Parameter matlab function ko input dena
# ============================================

def greet_with_name(name):
    print(f"Hello {name}! Ye parameter wala function hai.")

greet_with_name("Rahul")  # "Rahul" parameter hai
greet_with_name("Priya")  # Dobara use kar sakte hain


# ============================================
# 3. FUNCTION - 2 Parameter aur Return
# Return matlab function kuch wapas deta hai
# ============================================

def add_numbers(a, b):
    result = a + b
    return result

sum_result = add_numbers(5, 3)
print(f"5 + 3 = {sum_result}")  # Output: 5 + 3 = 8


# ============================================
# 4. METHOD - Class ke ANDAR wala Function
# Method hamesha class ke andar banta hai
# Aur usme pehla parameter 'self' hota hai
# ============================================

class Student:
    def introduce(self, name, age):
        print(f"Mera naam {name} hai aur meri umar {age} saal hai.")

# Method ko call karne ke liye pehle object banana padega
student1 = Student()
student1.introduce("Amit", 20)  # Method call ho gaya
