# P08 – Composition (Employee ↔ PersonalInfo + Company)

## 📌 Overview
This project demonstrates **object composition** in Java (the “has-a” relationship).
An `Employee` *has* a `PersonalInfo` object and *has* a `Company` object.  
Unlike inheritance (“is-a”), composition lets us **assemble** complex objects from simpler ones and swap parts independently.

---

## 🛠 Concepts Shown
- **Composition (has-a)**: `Employee` contains `PersonalInfo` and `Company`
- **toString() overrides** for readable logging/printing
- **Constructor wiring** to inject component objects

---

## 📂 Project Structure
P08-composition/
└── src/
└── org/
└── studyeasy/
├── Company.java # name, classification, toString()
├── PersonalInfo.java # fullName, age, gender, toString()
├── Employee.java # salary, bonus + has-a PersonalInfo, Company
└── Main.java # demo / runner
