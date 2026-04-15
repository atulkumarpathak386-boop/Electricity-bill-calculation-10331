# ⚡ Electricity Bill Calculation System (OOP)

A Java-based application designed to calculate electricity bills for consumers based on a multi-tier (slab-based) pricing model. This project demonstrates core Object-Oriented Programming (OOP) principles such as Encapsulation, Separation of Concerns, and Object Interaction.

## 📖 Project Overview

This system allows for the management of consumer data and uses a dedicated calculation engine to determine total costs based on energy consumption. It is designed to be modular, making it easy to update tariff rates or add new features like taxes and fixed charges.

### ✨ Key Features
- **Consumer Management:** Stores Consumer ID, Name, and Units Consumed.
- **Slab-Based Pricing:** Implements tiered billing logic:
  - 0 – 100 units: ₹1.5/unit
  - 101 – 200 units: ₹2.5/unit
  - 201 – 300 units: ₹4.0/unit
  - Above 300 units: ₹6.0/unit
- **Encapsulation:** Uses private fields and public getters to protect data.
- **Separation of Concerns:** Data handling (`Consumer` class) is separated from business logic (`TariffCalculator` class).

## 🛠️ System Design

The project follows a modular design with three main components:
1. **Consumer.java:** The data model representing the customer.
2. **TariffCalculator.java:** The logic engine that processes units and calculates the bill.
3. **Main.java:** The entry point that handles user input and displays the output.



## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher.
- VS Code (with Extension Pack for Java) or any Java IDE.

### Installation & Execution
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/your-username/Electricity-Bill-System.git](https://github.com/your-username/Electricity-Bill-System.git)
