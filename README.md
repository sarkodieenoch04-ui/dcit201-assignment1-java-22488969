# DCIT 201 – Java Assignment 1

## Student Information

- **Name:** Enoch Sarkodie Ofori
- **Student ID:** 22488969
- **Course:** DCIT 201
- **Assignment:** Java Assignment 1

## GitHub Repository

Repository link: `https://github.com/sarkodieenoch04-ui/dcit201-assignment1-java-22488969`

## Project Structure

This project contains four Java programs demonstrating the main Object-Oriented Programming concepts.

```text
DCIT-201-JAVA-22488969
│
├── q1-encapsulation
│   ├── MoMoWallet.java
│   └── WalletTest.java
│
├── q2-inheritance
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
│
├── q3-polymorphism
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
│
├── q4-abstraction
│   ├── Notification.java
│   ├── Schedulable.java
│   ├── SmsNotification.java
│   ├── EmailNotification.java
│   ├── PushNotification.java
│   ├── NotificationService.java
│   └── NotificationTest.java
│
├── .gitignore
└── README.md
```

## How to Compile and Run

Open the terminal in VS Code and move into the folder for the question you want to run.

### Question 1 – Encapsulation

```powershell
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2 – Inheritance

```powershell
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3 – Polymorphism

```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4 – Abstraction

```powershell
cd q4-abstraction
javac *.java
java NotificationTest
```

Each question is compiled and run separately.

---

# Question 1 – Encapsulation

## Explanation

### 1. Why is there no setBalance() method?

There is no `setBalance()` method because users should not be able to change their wallet balance directly. The balance should only change through approved operations such as depositing, withdrawing and transferring money. This helps protect the wallet from incorrect transactions.

### 2. Why is there no getPin() method?

There is no `getPin()` method because the PIN is private information. Allowing other parts of the program to access it could expose the user's security details.

### 3. What could go wrong if balance were public?

If the balance were public, anyone could change it directly. They could set it to a negative amount or increase it without depositing money. This would bypass the wallet's security checks and transaction rules.

## Program Output

```text
===== MOBILE MONEY WALLET TEST =====
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal exceeding balance: false
Withdrawal exceeding daily limit: false
Successful PIN change: true
Withdrawal with new PIN: true
Invalid phone number caught: Phone number must be 10 digits starting with 0.

===== FINAL WALLET DETAILS =====
Enoch (024****567): GHS 7400.00
Kwame (055****543): GHS 500.00
Enoch's transactions: 5
Kwame's transactions: 1
```

---

# Question 2 – Inheritance

## Explanation

### 1. Draw the inheritance hierarchy.

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

`Vehicle` is the parent class. `Trotro`, `Taxi` and `IntercityBus` inherit from it. `VipBus` inherits from `IntercityBus`.

### 2. What happens when you try to override getRegistrationNumber() in Taxi?

The compiler produces an error because `getRegistrationNumber()` is declared as `final` in the `Vehicle` class.

A representative error is:

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle;
overridden method is final
```

### 3. Explain the error.

The `final` keyword prevents a method from being overridden by a child class. This means that subclasses such as `Taxi` cannot provide a different version of `getRegistrationNumber()`. It helps keep the registration number method consistent across all vehicle types.

## Program Output

```text
===== TRANSPORT FARE SYSTEM =====
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Legon
Fare for 20 km: GHS 26.00
--------------------------------
Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 60.00
--------------------------------
Reg: GR-9012-24 | Capacity: 50 | Company: VIP Jeoun
Fare for 20 km: GHS 70.00
--------------------------------
Reg: GR-3456-24 | Capacity: 40 | Company: STC | Wi-Fi: Yes
Fare for 20 km: GHS 135.00
--------------------------------
```

---

# Question 3 – Polymorphism

## Explanation

### 1. Which parts show compile-time and run-time polymorphism?

Compile-time polymorphism is shown through method overloading in the `calculateBonus()` method. The method can calculate a bonus using different numbers of arguments.

Run-time polymorphism is shown through method overriding. The employee subclasses provide their own versions of methods such as `calculatePay()` and `getRole()`.

### 2. Why does each employee print the correct role even though the array type is Employee[]?

The array is declared as `Employee[]`, but it can hold objects of classes that inherit from `Employee`.

When a method is called, Java checks the actual object type and uses the overridden method in that class. This is why each employee displays the correct role and payment.

## Program Output

```text
===== STAFF PAYROLL SYSTEM =====
Staff ID: EMP001
Name: Enoch
Role: Salaried
Pay: GHS 5000.00
------------------------------
Staff ID: EMP002
Name: Ama
Role: Hourly
Pay: GHS 3800.00
------------------------------
Staff ID: EMP003
Name: Kwame
Role: Commission
Pay: GHS 4000.00
------------------------------
Staff ID: EMP004
Name: Akosua
Role: Intern
Pay: GHS 1200.00
------------------------------
Total Payroll: GHS 14000.00
10% Bonus for Enoch: GHS 500.00
15% Bonus for Enoch: GHS 750.00

===== EMPLOYEE DESCRIPTIONS =====
Enoch receives a fixed monthly salary.
Ama worked 180.0 hours.
Kwame made sales worth GHS 20000.00.
Akosua receives a fixed stipend of GHS 1200.00.
```

---

# Question 4 – Abstraction

## Explanation

### 1. What happens when you try to create a Notification object directly?

The compiler produces an error because `Notification` is an abstract class. Abstract classes cannot be used to create objects directly.

The error is generally similar to:

```text
Notification is abstract; cannot be instantiated
```

### 2. Why is Notification an abstract class while Schedulable is an interface?

`Notification` is an abstract class because SMS, Email and Push notifications share common information such as the recipient and message. It also provides common notification behaviour while allowing subclasses to implement their own specific methods.

`Schedulable` is an interface because it defines a scheduling ability. SMS and Email notifications can implement this ability, while Push notifications do not have to.

## Program Output

```text
===== SENDING NOTIFICATIONS =====
Channel: SMS
Recipient: 0241234567
Message: Your examination results are n...
Cost: GHS 0.05
------------------------------
Channel: Email
Recipient: student@gmail.com
Message: Your registration was successf...
Cost: GHS 0.00
------------------------------
Channel: Push Notification
Recipient: tok_123456789
Message: You have received a new notifi...
Cost: GHS 0.00
------------------------------
FAILED: Invalid recipient for SMS
------------------------------
Channel: SMS
Recipient: 0551234567
Message: This is a very long SMS messag...
Cost: GHS 0.10
------------------------------

Total Notification Cost: GHS 0.15

===== SCHEDULING NOTIFICATIONS =====
SMS: SMS scheduled for 2026-12-28 10:00 AM
Email: Email scheduled for 2026-12-28 10:00 AM
SMS: SMS scheduled for 2026-12-28 10:00 AM
```

---

# AI Usage Declaration

I used ChatGPT to help me understand the assignment requirements, explain Java concepts, generate and review code, and troubleshoot compilation errors. I also ran and tested the programs and used the explanations to understand how the different classes and methods work.