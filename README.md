# 🏧 Smart-Bank ATM & Personal Banking Simulator

A console-based ATM and personal banking application built in **Java** to simulate real-world banking workflows, security authentication, and transaction validation.

## 🚀 Key Features
* **PIN Authentication with Lockout (`for` loop & `if-else`):** Users get a maximum of 3 attempts to enter the correct 4-digit PIN (`4321`) before the card is temporarily blocked.
* **Interactive Session Menu (`do-while` loop & `switch`):** Keeps the banking session active continuously until the user chooses to exit.
* **Strict Input Validation (`while` loop):** Prevents zero or negative deposits and withdrawals without crashing the program.
* **Real-World Banking Rules (Relational & Logical Operators):** Enforces a minimum account balance (`Rs. 500`), single-transaction withdrawal limits (`Rs. 25,000`), and low-balance alerts.
* **Session Mini-Statement (Arithmetic Operators):** Tracks total deposits, total withdrawals, transaction count, and net session cash flow.

## 🛠️ Core Java Concepts Applied
* Variables, Constants (`final`), and Data Types (`int`, `double`, `boolean`)
* Arithmetic, Relational, and Logical Operators
* Conditional Logic (`if-else` ladders and `switch-case`)
* Control Flow Loops (`for`, `while`, and `do-while`)
* User Input Handling (`java.util.Scanner`)

## 💻 How to Run
1. Clone the repository or download `SmartATM.java`.
2. Compile the program:
   ```bash
   javac SmartATM.java

java SmartATM

