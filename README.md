# DCIT201 Assignment 1: OOP Principles in Java

**Name:** Caleb paa kwasi Cobbina
**Student ID:** 22439446
**Repository:** https://github.com/dukecaleb413-coder/dcit201-assignment1-java-22439446

## Question 1: Encapsulation (MoMoWallet)

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Valid deposit (6000): true
Invalid deposit (-50): false
Invalid deposit (0): false
Withdraw wrong PIN (200): false
Withdraw valid (500): true
Transfer to self: false
Transfer to null: false
Transfer Ama -> Kwame (1000): true
Withdraw > balance (99999): false
Withdraw > daily limit (4000): false
Change PIN wrong old: false
Change PIN bad format: false
Change PIN valid: true
Withdraw with new PIN (200): true
Caught invalid phone: Phone number must be 10 digits starting with 0.

Final Wallets:
Ama Mensah (024****567): GHS 4300.00 | txCount=4
Kwame Boateng (020****543): GHS 1000.00 | txCount=1
```

### Answer
`MoMoWallet` omits `setBalance()` so callers cannot overwrite the balance directly and bypass validation rules like positive amounts, available funds, `DAILY_LIMIT`, `withdrawnToday`, and `transactionCount` updates. It omits `getPin()` so the user's PIN is never exposed outside the class after construction or PIN changes. If `balance` were `public`, external code could set negative balances, steal or fabricate money, exceed the daily withdrawal limit without tracking it, and leave `transactionCount` out of sync with actual wallet activity.

## Question 2: Inheritance

### How to run
cd q2-inheritance
javac *.java
java VehicleTest

### Output
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | 20km Fare: GHS 19.00
Reg: GW-5521-23 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 42.00
Reg: AS-9012-24 | Capacity: 45 | Company: STC | 20km Fare: GHS 50.00
Reg: GT-7788-25 | Capacity: 38 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 82.50 

### Hierarchy diagram
Vehicle
Trotro
Taxi
IntercityBus
VipBus

### Compiler error (trying to override a final method)
```
Taxi.java:17: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

Here is the finished **Question 2: Inheritance** section for your `README.md`, including the explanation of your compiler error. Paste your actual `java VehicleTest` console output into the `### Output` block (and double-check that it matches what your program prints).

```markdown
## Question 2: Inheritance

### How to run

```

cd q2-inheritance
javac *.java
java VehicleTest

```

### Output

```

(paste your terminal output from java VehicleTest here)

```

### Hierarchy diagram

```

Vehicle
Trotro
Taxi
IntercityBus
VipBus

```

### Compiler error experiment & explanation

```

Taxi.java:17: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
^
overridden method is final
1 error

```

A `final` method cannot be overridden by any subclass, so this error tells you at compile time—before the program can even run—that `Taxi` is breaking `Vehicle`'s contract. `Vehicle` marks `getRegistrationNumber()` as `final` because the registration number identifies the vehicle, and allowing a subclass to alter what it returns could cause misidentified vehicles, spoofed plates, or broken tracking and billing records.

```

## Question 3: Polymorphism

### How to run
cd q3-polymorphism
javac *.java
java PayrollTest

### Output
[ST-01] Dr. Mensah (Salaried): GHS 6500.00
-> Dr. Mensah is on a fixed amount.
[ST-02] Kojo Owusu (Hourly): GHS 4562.50
-> Kojo Owusu worked 175.0 hours.
[ST-03] Efua Darko (Commission): GHS 3200.00
-> Efua Darko sold GHS 15000.00.
[ST-04] Yaw Nyarko (Intern): GHS 1200.00
-> Yaw Nyarko is on a fixed amount.

Total Payroll: GHS 15462.50
Bonus (default 10%) for Efua Darko: GHS 320.00
Bonus (15%) for Efua Darko: GHS 480.00

### Answer
Compile-time polymorphism is shown by the overloaded Payroll.calculateBonus methods, which Java chooses between at compile time based on the arguments, while run-time polymorphism is shown by the overridden calculatePay() and getRole() methods, which Java chooses between at run time based on the actual object. Because the array holds real HourlyEmployee, CommissionEmployee and Intern objects and Employee.toString() calls getRole() and calculatePay(), each employee prints its own role and pay even though the array type is Employee[]

## Question 4: Abstraction
### How to run
cd q4-abstraction
javac *.java
java NotificationTest

### Output
[SMS] to 0241234567 | "Midterm starts at 8am." | Cost: GHS 0.05
[SMS] to 0501112233 | "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA..." | Cost: GHS 0.10
[Email] to student@ug.edu.gh | "Timetable updated." | Cost: GHS 0.00
[Push] to tok_device_98765 | "New grade posted." | Cost: GHS 0.00
FAILED [Email] Invalid recipient: invalid-email
FAILED [Push] Invalid recipient: short
Total valid notification cost: GHS 0.15

Scheduled SMS to 0241234567 for 2026-12-28 08:00
Scheduled SMS to 0501112233 for 2026-12-28 08:00
Scheduled Email to student@ug.edu.gh for 2026-12-28 08:00


### Compiler error experiment & explanation
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
Notification n = new Notification("a", "b");
^
1 error

The compiler refuses `new Notification("a", "b")` because `Notification` is an incomplete blueprint with abstract methods (such as `getChannel()`, `isValidRecipient()`, and `getCost()`) that have no body, so a plain `Notification` object would not know what to execute. `Notification` is an abstract class because all channels share the same fields (`recipient`, `message`) and the `final` `send()` template, while each subclass supplies its own validation and pricing rules. `Schedulable` is an interface because scheduling is an optional capability that only some channels support (`SmsNotification` and `EmailNotification`, not `PushNotification`), and Java allows a class to extend only one superclass while implementing multiple interfaces.

## AI tool statement
I used an AI tool (Claude) during this assignment only for explanations and troubleshooting. It explained concepts, helped me set up Git and GitHub Desktop, and helped me understand VS Code and PowerShell errors. It also reviewed my Q1 output and README. I wrote all of the Java code and the README answers myself.
