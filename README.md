# Core Banking & Financial Management System

A production-ready Object-Oriented Programming (OOP) simulation built in Java that models real-world banking infrastructure, account hierarchies, and credit operations. This project was developed to practice robust backend architectures, class isolation, encapsulation, and type polymorphism.

## 🚀 Key Architectural Features & OOP Concepts

* **Inheritance & Polymorphism:** Utilizes a strict class hierarchy where `VadesizHesap` (Checking Account) and `YatirimHesabi` (Investment Account) extend the abstract/base behaviors of `BankaHesabi` while implementing domain-specific transactions.
* **Encapsulation & Data Security:** Implements clean encapsulation using private/protected fields with tailored getters and immutable properties (e.g., `IBAN` generation cannot be modified post-instantiation).
* **Algorithmic Validation:** Includes an active look-up constraint system (`ArrayList` indexing) ensuring that every newly generated 24-digit IBAN and 16-digit Credit Card number is unique globally across the simulation.
* **Comprehensive Validation Logic:** Restricts unauthorized operations through strict runtime conditional blocks (e.g., stopping over-drafting, managing credit limits accurately, and locking debt repayment ceilings).

## 🛠️ Tech Stack & Concepts Covered
* **Language:** Java (JDK 8+)
* **Architecture:** Component/Package-based design (`accounts`, `cards`, `people`, `service`, `main`).
* **Core Concepts:** OOP (Inheritance, Overriding, Encapsulation), File I/O structure preparation, State management, Data validation.

## 📂 Class Breakdown & Business Logic

1. **`BankaHesabi`:** The base account manager that enforces unique `IBAN` configuration upon object instantiation via a string-builder generation loop.
2. **`VadesizHesap` (Checking):** Acts as the primary transactional backend layer. Manages peer-to-peer balance transfers (`paraTransferi`) and orchestrates real-time credit card debt payments (`krediKartiBorcuOdeme`) with cascading variable updates.
3. **`YatirimHesabi` (Investment):** Implements dynamic, isolated investment operations including safe deposits and withdrawals.
4. **`KrediKarti` (Credit Card):** Manages debt cycles, dynamic spending ceilings (`kullanilabilirLimit`), and independent card generation constraints.
5. **`BankaService`:** Serves as the central orchestration/service layer (Facading business modules) connecting employees, consumers, accounts, and card activations seamlessly.

## 💻 Sample Terminal Workflow Execution
The application validates operations at startup by setting up test fixtures (Employee, Customer), opening isolated accounts, applying multi-step transaction steps, and keeping strict tracking logs:
