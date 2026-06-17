# DecodeLabs Projects Repository 🎯

Welcome to the **DecodeLabs** projects repository! This repository contains a collection of interactive, console-based Java applications.

---

## 📁 Repository Projects

### Project 1: Number Guessing Game 🎲
A game where players guess a randomly generated number within a configured range, featuring attempts limits and performance statistics.
* **File:** [NumberGame.java](file:///c:/Users/ACER/OneDrive/Documents/decodelabs/NumberGame.java)
* **Status:** Complete (on `main` branch)

### Project 2: Student Grade Calculator 📊
An application that takes marks (out of 100) for multiple subjects, computes the total marks, calculates the average percentage, and assigns grades and GPA based on performance.
* **File:** [StudentGradeCalculator.java](file:///c:/Users/ACER/OneDrive/Documents/decodelabs/StudentGradeCalculator.java)
* **Status:** Complete (on `student-grade-calculator` branch)

### Project 3: ATM Interface 🏦
A console-based ATM interface built using object-oriented principles. Implements balance inquiries, secure PIN authentication, deposits, withdrawals, and comprehensive validation rules.
* **File:** [ATMInterface.java](file:///c:/Users/ACER/OneDrive/Documents/decodelabs/ATMInterface.java)
* **Status:** Complete (on `atm-interface` branch)

---

## 🚀 How to Compile and Run

Make sure you have Java Development Kit (JDK) installed.

### Project 1: Number Guessing Game
```bash
javac NumberGame.java
java NumberGame
```

### Project 2: Student Grade Calculator
```bash
javac StudentGradeCalculator.java
java StudentGradeCalculator
```

### Project 3: ATM Interface
```bash
javac ATMInterface.java
java ATMInterface
```

---

## 🔒 Project 3 Specifications

The ATM application connects directly to a secure `BankAccount` object. 

- **Default Account:** `12345678`
- **Default PIN:** `4321`
- **Starting Balance:** `$500.00`
- **Validation Rules:**
  - Withdrawal amounts must not exceed the current account balance.
  - Deposit and withdrawal amounts must be positive values.
  - Transactions require successful PIN validation before accessing the menu.
