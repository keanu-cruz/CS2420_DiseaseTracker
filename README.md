# Outbreak Tracker  
**CS 2420 - Section 002 - Fall 2026**

**Team Members:**

* Keanu Cruz  
* Caliana Caldwell 

---

## Overview of the Project
Outbreak Tracker is a Java-based disease transmission simulator that models how an infectious disease spreads through a population over time. The application simulates interactions between individuals and demonstrates how factors such as vaccination rates, transmission probability, and recovery time influence the progression of an outbreak.  

The application features an interactive JavaFX interface that allows users to configure simulation parameters, advance the simulation one day at a time, monitor population statistics, and analyze connections within the population network.  


---

## Data Structures and Algorithms
This program incorporates several data structures and algorithms from Princeons Algs 4 library:
* **Symbol Table:** Stores a person and retrieves a person based on their unique IDs.  
* **Graph:** Represents contact relations between individuals and allows for disease transmission.
* **Breadth First Search:** Used to analyze contact paths and trace them back to Patient Zero.
* **StdRandom:** Used to generate random contact encounters and plotting position for Graph drawing.

## The Implemented Operations

**Part 1 - Person and Population Structures**

#### Requirements:
*  A Person must represent on individual in a population.  
*  A Person holds an ID, Infection Status, Vaccination Status, and Number of Days infected.  
*  A Population represents a larger group of people.  
*  A Population has a SymbolTable to hold a group of people.  
*  A Population contains a contact graph in order to exchange infections and identify contact to Patient Zero.  
<br>

**Part 2 - Disease Simulation and Statistic Generation**

#### Requirements:
* Statistic Generation is used to identify counts for the number of people Susceptible, Infected, Vaccinated, and Recovered.  
* Disease Simulation injects Patient Zero with an infection and vaccinates a population.  
* Disease Simulation will simulate one day of an infection spread.  
* Each day simulated gives the opportunity for 3 random contacts to be infected based on a chance roll against a transmission rate.  
<br>

**Part 3 - Interactive GUI Application**

#### Requirements:
* Provides an easy visualizer for a user to simulate disease spread across a period of time.  
* GUI includes a Stats Dashboard to keep track of population counts.  
* GUI includes a drawn graph that will update as user advances day.  
* GUI includes Network Anaylzer Box that will display a person, their days infected, current status of infection, and path to Patient Zero.  
* GUI includes controls to Start, Advance to the Next Day, Reset, and Analyze Network for the simulation.  
<br>

---

## How to Build & Run
1. Import the project into Eclipse IDE.  
2. Make sure that you have Java SE 21 or a newer edition installed.
3. Go to configure Java Build Path -> Libraries -> Highlight javafx in classpath -> Edit then attach locally stored JavaFX SKD version 21.0.13.1.
4. Run the `Launcher` class to execute the GUI and Run Simulations.  
5. The program will provide a GUI that allows for user interaction to view disease spread within a given population.  

---

## Folder Structure
* `CS2420_DiseaseTracker` > Eclipse Project  
  * `CS2420_DiseaseTracker/src/diseaseTracker/...` > Implementation  
    * `DiseaseSimulator.java`  
    * `DiseaseTrackerController.java`  
    * `DiseaseTrackerGUI.java`  
    * `GraphDrawer.java`  
    * `InfectionStatus.java`  
    * `Launcher.java`  
    * `Person.java`  
    * `Population.java`  
    * `StatisticsSimulator.java`  
    * `src/diseaseTracker/resources/...`  
      * `application.css`  
      * `DiseaseTracker.fxml`  
* `docs/...` > Planning Artifacts  
* `lib/...` > Princeton Algs 4 Dependency    
* `README.md` < You Are Here.  
