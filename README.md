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
(to be added)

## Question 3: Polymorphism
(to be added)

## Question 4: Abstraction
(to be added)

## AI tool statement
I used an AI tool (Claude) during this assignment only for explanations and troubleshooting. It explained concepts, helped me set up Git and GitHub Desktop, and helped me understand VS Code and PowerShell errors. It also reviewed my Q1 output and README. I wrote all of the Java code and the README answers myself.