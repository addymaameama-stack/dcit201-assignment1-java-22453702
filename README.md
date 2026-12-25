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
I used Claude to guide me in the creation of ReadME and gitignore on IntelliJ. Also helped me write the "How to run" in my README.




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




