#DCIT 201 Assignment 1

Name: Addy Maame Ama Boakyewaa

Student ID: 22453702

Repository:https://github.com/addymaameama-stack/dcit201-assignment1-java-22453702

## Question 1: Encapsulation

### How to run
    Prerequisites:Java JDK 21 installed
    javac *.java
    java WalletTest

### Output
```
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer to Kofi: true
More than balance: false
Over daily limit: false
PIN change: true
Error caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 7500.00
Kofi Boateng (020****543): GHS 300.00
```

### In my README

I didn't include setBalance() because the balance should only change through
deposit(), withdraw() and transfer(). These methods check the rules before
changing anything. I also didn't include getPin() because the PIN is secret,
and no other class should be able to read it.

If balance were public, any code could set it to whatever it wants, even a
negative number. It would skip the PIN check and the daily limit, and the
change wouldn't be counted as a transaction. This is why encapsulation is
important here.

## AI tools statement
I used Claude to guide me in the creation of ReadME and gitignore on IntelliJ. Also helped me on how to write the "How to run" in my README.




## Question 2: Inheritance (Transport Fares)

### How to run
    Prerequisite:Java JDK 21 installed
    javac *.java
    java VehicleTest

### Output
```
Reg: GR-1234-24 
Capacity: 15 
Route: Madina - Circle
Fare for 20 km: GHS 21.0

Reg: GW-5678-23 
Capacity: 4 
A/C: Yes
Fare for 20 km: GHS 48.0

Reg: AS-9012-22 
Capacity: 45 |
Company: STC
Fare for 20 km: GHS 70.0

Reg: GT-3456-24 
Capacity: 30 
Company: VIP Transport 
Wi-Fi: Yes
Fare for 20 km: GHS 135.0
```


## In my README
### Class hierarchy
    Vehicle
    |-- Trotro
    |-- Taxi
    |-- IntercityBus
        |--VipBus

### Overriding getRegistrationNumber() in Taxi
I tried to override getRegistrationNumber() in Taxi,and I got this error:

    Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
        public String getRegistrationNumber() {
                      ^
      overridden method is final
    1 error


I got this error because the method is final in Vehicle.Final means you cannot override it,so Taxi cannot change it.That is why the compiler did not allow it.

## AI tools statement
I used Claude to help me understand why there was a compiler error in overriding the 'getRegistrationNumber() in Taxi'.

# Question 3: Staff Payroll
### How to run
    Prerequisites:Java JDK 21 installed
    javac *.java
    java PayrollTest

### output
```
E001 | Ama Mensah | Salaried | GHS 4500.00
E002 | Kofi Boateng | Hourly | GHS 3500.00
E003 | Efua Owusu | Commission | GHS 2500.00
E004 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 11700.00
Default bonus: GHS 450.00
15% bonus: GHS 675.00
Ama Mensah is on a fixed amount
Kofi Boateng worked 170 hours
Efua Owusu sold GHS 10000.00
Yaw Asante is on a fixed amount
```

## In my README
### Compile-time polymorphism
I did this one with method overloading in 'Payroll'. I made two methods with the same name:
- 'calculateBonus(Employee e)'
- 'calculateBonus(Employee e, double percent)'.

They have the same name but the second one takes one extra thing. So when I call it with one thing,Java uses the first one, and when I call it with two things, it uses the second one. The compiler decides which one to use.

### Run-time polymorphism
I did this one with method overriding:
- 'HourlyEmployee' and 'CommissionEmployee' override 'calculatePay()'.
- 'HourlyEmployee', 'CommissionEmployee' and 'Intern' override 'getRole()'.

So even though they all have the same method name,each one runs its own version.

### Why each employee prints the correct role
Payroll keeps a list of 'Employee', but inside the list I put different types like 'HourlyEmployee' and 'Intern'.So when I loop and call 'getRole()', Java does not use the one in 'Employee', it uses the one for the real object. That is why each employee prints its own correct role.


# Question 4: Student Notification Service
## How to Run
```
Prerequisite:Java JDK 21 installed
javac *.java
java NotificationTest
```

## Output
```
SMS | 0241234567 | Dear student, this is a remind... | GHS 0.10
Email | ama@st.ug.edu.gh | Your exam timetable is now ava... | GHS 0.00
Push | tok_abc12345 | Class cancelled today. | GHS 0.00
Failed: invalid recipient 12345 for SMS
Total cost: GHS 0.10
SMS to 0241234567 scheduled for 2027-01-11 08:00
Email to addymaameama@gmail.com scheduled for 2027-01-11 08:00
```

## In my README 

### Creating a Notification object
I tried this line inside 'main' in 'NotificationTest':
```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:
```
NotificationTest.java:13: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is abstract, so an object cannot be created from it directly. Some of its methods have nobody, so an object must be created from a subclass. I removed the line so the program compiles again.

### Why Notification is an abstract class
All notifications share the same fields such as recipient and message, and the same 'send()' method. So I made 'Notification' an abstract class to hold the things they share,and leave the channel details to the subclasses.

### Why Schedulable is an interface
Not all notifications can be scheduled.So I made 'Schedulable' an interface, so SMS and email add 'schedule()'and push  leave it out. A class can extend only one class, but it can implement more than one interface.
