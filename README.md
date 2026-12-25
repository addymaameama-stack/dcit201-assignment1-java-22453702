#DCIT 201 Assignment 1

Name: Addy Maame Ama Boakyewaa

Student ID: 22453702

Repository:https://github.com/addymaameama-stack/dcit201-assignment1-java-22453702

## Question 1: Encapsulation

### How to run
    Prerequisites:Java JDK 17+installed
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
There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules first. There is no getPin() because the PIN is secret and no other class should be able to read it. If balance were public, any code could set it to any value, even a negative one, without a PIN, the daily limit or counting a transaction.

## AI tools statement
I used Claude to guide me through creation of repository on GitHub, and ReadME and gitignore on IntelliJ. Also helped me write the "How to run" in my README.