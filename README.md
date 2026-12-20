# SmartPlant — GoF Design Patterns Project

**University of Constantine 2 – Abdelhamid Mehri**  
Faculty of New Technologies of Information and Communication (NTIC)  
Master 1 – Software Engineering (2026–2027)  

**Course Coordinator:** Dr. Kamel Boukhelfa  
**Team Members:**
- Adjenef Samira
- Teir Manel
- Meraba Zineb Rayane

---

## Project Overview

**SmartPlant** is a Java Swing desktop application built with **Maven** following the **MVC (Model-View-Controller)** architecture. It monitors and simulates a smart garden connected to an **ESP32 IoT circuit on Wokwi** via **Eclipse Paho MQTT** (`tcp://broker.hivemq.com:1883`).

### Key Features
- Manage garden entities (`Cactus du Salon`, `Fleur Wokwi`, and `Réservoir d'eau`).
- Water plants with safety checks (tank level >= 25% and plant not saturated).
- Receive real-time soil moisture updates from Wokwi (`smartplant/moisture`) and publish pump commands (`smartplant/action` -> `WATER_ON`).
- Refill the shared water tank and simulate time/evaporation cycles.

---

## GoF Design Patterns Implemented

| Pattern | Family | Scope | Main Classes |
| :--- | :--- | :--- | :--- |
| **Factory Method** | Creational | Class | `PlantCreator`, `CactusCreator`, `FleurCreator`, `TankCreator`, `Plant`, `Cactus`, `Fleur`, `Tank` |
| **Facade** | Structural | Object | `GardenFacade`, `PlantController`, `PlantManager`, `Plant`, `MqttClient` |
| **State** | Behavioral | Object | `Plant`, `PlantState`, `FullState`, `NormalState`, `ThirstyState` |

---

## Project Structure

```text
├── images/                   (UI image assets: cactus, fleur, tank)
├── wokwi/                    (ESP32 Wokwi simulation code)
├── pom.xml                   (Maven configuration & Eclipse Paho MQTT dependency)
└── src/main/java/
    ├── smartplant/
    │   └── Main.java
    ├── smartplantModel/
    │   ├── Plant.java            (Abstract Product / State Context)
    │   ├── Cactus.java           (Concrete Product)
    │   ├── Fleur.java            (Concrete Product)
    │   ├── Tank.java             (Concrete Product)
    │   ├── PlantCreator.java     (Abstract Creator)
    │   ├── CactusCreator.java    (Concrete Creator)
    │   ├── FleurCreator.java     (Concrete Creator)
    │   ├── TankCreator.java      (Concrete Creator)
    │   ├── PlantState.java       (State Interface)
    │   ├── FullState.java        (Concrete State)
    │   ├── NormalState.java      (Concrete State)
    │   ├── ThirstyState.java     (Concrete State)
    │   └── PlantManager.java
    ├── smartplantView/
    │   └── PlantView.java
    └── smartplantController/
        ├── PlantController.java
        └── GardenFacade.java     (Facade)
```

---

## Wokwi IoT Simulation

The ESP32 hardware simulation (potentiometer/moisture sensor and pump control via MQTT) is available here:

- **Live Wokwi Project:** [SmartPlant Wokwi Simulation]([YOUR_WOKWI_LINK](https://wokwi.com/projects/480693448795361281))
- **MQTT Broker:** `tcp://broker.hivemq.com:1883`
- **Topics:** `smartplant/moisture` (sensor input) and `smartplant/action` (`WATER_ON` command)

---

## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/ADJSAMIRA/SmartPlant-DesignPatterns.git
   cd SmartPlant-DesignPatterns
   ```
2. Open the project as a **Maven** project in IntelliJ IDEA, Eclipse, or NetBeans (JDK 11+ recommended).
3. Load Maven dependencies (Eclipse Paho MQTT client from `pom.xml`).
4. Run `smartplant.Main`.
5. *(Optional)* Open and start the [Wokwi ESP32 simulation]([YOUR_WOKWI_LINK](https://wokwi.com/projects/480693448795361281)) connected to `broker.hivemq.com:1883` using topics `smartplant/moisture` and `smartplant/action`.
