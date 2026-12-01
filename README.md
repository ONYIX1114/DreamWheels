# 🚗 Dream Wheels — Java Console Car Showroom System

**Dream Wheels** is an interactive, console-based car showroom and purchasing application built in **Java**. Developed as a 3-person group project for our Object-Oriented Programming (OOP) coursework, it demonstrates clean class design, formatted CLI rendering, and end-to-end user workflow handling without external libraries.

---

## ✨ Features

* **Formatted 10-Car Inventory Table:** Browse a structured catalog of 10 vehicles spanning Sedans, SUVs, Hatchbacks, and Sports cars across Petrol, Diesel, Hybrid, and Electric fuel types.
* **Detailed Vehicle Spec Cards:** Look up any vehicle by its ID (`1–10`) to view a boxed specification card including body type, fuel type, model year, seating capacity, a **4-Year Service Warranty**, and automatic **On-Road Price** calculation (`Off-Road Price + $1,598`).
* **Interactive Purchase & Receipt Generation:** Select a car to buy, enter customer details (Name, Age, Address, Phone Number), and instantly generate a formatted purchase receipt in the terminal.
* **Input Validation & Exception Handling:** Validates menu choices and car IDs, wrapped in a `try-catch` block to gracefully handle invalid input types.

---

## 🧠 OOP Concepts Applied

| Concept | Implementation in Project |
| :--- | :--- |
| **Encapsulation** | All vehicle attributes (`id`, `brand`, `model`, `type`, `fuel`, `year`, `seats`, `price`) in `Car.java` are `private` and accessed through public getter methods. |
| **Interfaces** | `Car` implements the `Methods` interface to enforce a consistent contract for accessing vehicle properties. |
| **Inheritance** | `Menu` extends `MainMenu` in `Menu.java`, separating the welcome banner from the core navigation menu. |
| **Static Utility Methods** | Table headers, footers, and menu displays use `static` methods for clean, reusable CLI rendering. |

---

## 📁 Project Structure

```text
DreamWheels/
├── Car.java          # Car model, Methods interface, spec card & table formatting
├── Menu.java         # Menu & MainMenu classes (welcome banner and navigation)
└── DreamWheels.java  # Main entry point, vehicle catalog, purchase flow & receipt
```

---

## 🚀 How to Run

### Prerequisites
* **Java Development Kit (JDK)** 8 or higher installed on your machine.

### Steps
1. **Clone the repository:**
   ```bash
   git clone https://github.com/<your-username>/Dream-Wheels.git
   cd Dream-Wheels
   ```

2. **Compile the Java files** (make sure the `.java` files are inside the `DreamWheels/` folder to match the package declaration):
   ```bash
   javac DreamWheels/*.java
   ```

3. **Run the application:**
   ```bash
   java DreamWheels.DreamWheels
   ```

---

## 🖥️ Sample Console Output

```text
  ===========================================
  |                                         |
  |        WELCOME TO DREAM WHEELS          |
  |       Find the car that fits you        |
  |                                         |
  ===========================================

  ------------- MAIN MENU -------------
   1. Car List
   2. View a car details
   3. Buy a car
   0. Exit
  -------------------------------------
```

---

## 👥 Team Members

* **[Your Name]** — *[Your Role, e.g., Purchase Flow & Main Control Loop]*
* **[Teammate 1 Name]** — *[Role, e.g., Car Model, Interface & Table Formatting]*
* **[Teammate 2 Name]** — *[Role, e.g., Menu Inheritance & Input Validation]*

---

## 🔮 Future Improvements

* Save generated purchase receipts to `.txt` or `.csv` files.
* Add search and filter options by brand, fuel type, or budget.
* Upgrade the interface to a desktop GUI using JavaFX or Swing.