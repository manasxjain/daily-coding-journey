Day 3 - Function and Method Syntax with Parameter
Kya seekha?
Function kya hai?
Function ek block of code hai jo ek kaam karta hai. Ek baar bana lo, baar-baar use kar sakte ho.

Syntax:

Python

def function_name(parameter):
    # yahan code likho
    return result
def likhna zaroori hai
function_name tumhara naam hai
parameter matlab input jo function ko milega
return matlab function kuch wapas dega
Method kya hai?
Method bhi function jaisa hi hai, lekin ye class ke andar banta hai.

Syntax:

Python

class MyClass:
    def method_name(self, parameter):
        # yahan code likho
Method me pehla parameter hamesha self hota hai
Method ko call karne ke liye pehle object banana padta hai
Function vs Method - Fark
Function	Method
Class ke BAHAR banta hai	Class ke ANDAR banta hai
Seedha call hota hai greet()	Object se call hota hai obj.greet()
self nahi hota	Pehla parameter self hota hai
Examples
Bina parameter wala function
Python

def greet():
    print("Hello!")

greet()
Parameter wala function
Python

def greet_with_name(name):
    print(f"Hello {name}!")

greet_with_name("Rahul")
Return wala function
Python

def add_numbers(a, b):
    return a + b

result = add_numbers(5, 3)
print(result)  # 8
Method wala example
Python

class Student:
    def introduce(self, name, age):
        print(f"Mera naam {name} hai")

s = Student()
s.introduce("Amit", 20)
Galti jo hui / Dhyaan rahe
Function ko banane ke baad call karna bhool jata tha. Banana aur call karna 2 alag cheez hai.
Method me self likhna bhool gaya tha, isliye error aaya.
Parameter aur argument me confuse hota tha — parameter function ke andar likhte hain, argument call karte time dete hain.
