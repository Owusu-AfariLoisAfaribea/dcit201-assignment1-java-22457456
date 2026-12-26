
# DCIT201 Assignment 1 – Object-Oriented Programming Principles in Java

## Student Information
Name: [Owusu-Afari Lois Afaribea]
Student ID: 22457456
Program: BSc Information Technology

## GitHub Repository
[https://github.com/Owusu-AfariLoisAfaribea/dcit201-assignment1-java-22457456.git]

## Question 1: Encapsulation
The MoMoWallet class demonstrates encapsulation by keeping its data fields private and providing public methods to perform deposits, withdrawals, transfers and PIN changes.

### How to Run
cd q1-encapsulation
javac *.java
java WalletTest

### Output
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Successful withdrawal: true
Withdrawal above balance: false
Withdrawal above daily limit: false
Successful transfer: true
Change PIN: true
Invalid phone number was rejected.

Wallet 1: GHS 5500.00
Wallet 2: GHS 500.00

## Question 2: Inheritance
The vehicle hierarchy is:

Vehicle
- Trotro
- Taxi
- IntercityBus
  - VipBus

The subclasses inherit common properties and methods from Vehicle. They also override methods where necessary to provide their own fare calculations and details.

### How to Run
cd q2-inheritance
javac *.java
java VehicleTest

### Output
Trotro fare: GHS 21.00
Taxi fare: GHS 48.00
IntercityBus fare: GHS 50.00
VipBus fare: GHS 90.00

### Final Method Demonstration
The attempt to override getRegistrationNumber() in Taxi produces a compiler error because the method is declared final in Vehicle. A final method cannot be overridden by a subclass.

Compiler error:
[PS C:\Users\Lenovo\IdeaProjects\dcit201-assignment1-java-22457456\q2-inheritance> javac *.java
Taxi.java:34: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
^
overridden method is final
1 error]

## Question 3: Polymorphism
Compile-time polymorphism is demonstrated through method overloading in Payroll using calculateBonus() with different parameters.

Runtime polymorphism is demonstrated through method overriding in the employee subclasses. Each employee provides its own implementation of calculatePay() and getRole().

The Employee array can store different employee subclasses because they all inherit from Employee. When calculatePay() is called, Java uses the actual object's overridden method.

### How to Run
cd q3-polymorphism
javac *.java
java PayrollTest

### Output
Total payroll: GHS 11500.00
Default bonus: GHS 400.00
Custom bonus: GHS 600.00

## Question 4: Abstraction
The Notification class is an abstract class that defines common properties and abstract methods for different notification types.

SMS, Email and Push provide their own implementations of the abstract methods.

The Schedulable interface defines a scheduling method. SMS and Email implement this interface, while Push does not.

### How to Run
cd q4-abstraction
javac *.java
java NotificationTest

### Output
SMS cost: GHS 0.10
Email cost: GHS 0.00
Push cost: GHS 0.00
Invalid recipient rejected.
Total cost: GHS 0.10
SMS and Email scheduled successfully.

### Abstract Class Demonstration
Trying to create an object directly from Notification produces a compiler error because Notification is abstract. Abstract classes cannot be instantiated directly.

Compiler error:
[PS C:\Users\Lenovo\IdeaProjects\dcit201-assignment1-java-22457456\q4-abstraction> javac *.java
NotificationTest.java:10: error: Notification is abstract; cannot be instantiated
Notification test = new Notification("test", "test");
^
1 error]

## Use of AI
AI was used to assist with understanding the assignment requirements, debugging errors and improving the Java code. I reviewed and tested the programs by compiling and running them.
