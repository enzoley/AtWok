# AtWok

## Description

"AtWok" is a project simulating interactions in a restaurant environment. It models elements such as customers, buffets, and stands to represent an interactive and synchronized dining process. This project is written in Java and leverages multi-threading mechanisms to coordinate the different entities.

## Context

The project is a lab assignment for the Concurrency and Operating Systems module. Its main objective is to use the various synchronization techniques studied in class to efficiently manage concurrent access to shared resources and address synchronization issues in a multi-threaded environment.

## How to launch

- Open your favorite terminal.
- Go into the ```WokDev/src/main/java/dev``` folder.
- execute the command : ```javac *.java```
- go back into the ```java``` folder.
- launch the command : ```java dev.Restaurant```

## Main Features

- Client Management: Clients can sit, choose food, go to stands, eat, and leave the restaurant.
- Buffet Components: Each component (fish, vegetables, meat and Noddle) is managed dynamically with actions like "taking food" or "adding food".
- Interactive Stand: Stand enable interactions between customers and chief.

## Project Structure

- ```dev/```: Contains the main source files.
  - ```Buffet```: Manages the different food components.
  - ```Stand```: Merged with the chief. Coordinates interactions between clients and cooks.
  - ```Client```: Implements customer behaviors and actions.
  - ```Employee```: Simulate the behavior of the employee and actions.
  - ```Restaurant```: Main class containing the buffet, employee and stand instances. To launch to start the simulation.

## Synchronization management

1. When a client wants to enter the restaurant and sit at a table, they call ```acquire``` on the ```Semaphore```.
   - If there is available capacity, they receive a "ticket" and can enter.
   - If the restaurant is full, the client must wait until another client leaves. 
2. When a client leaves the restaurant, they call ```release``` on the ```Semaphore```.
   - This frees up a "ticket," allowing the next waiting client to enter.
3. When a client wants to take some food at the buffet, client behavior uses ```synchronized``` method and:
   - If there is enough food, he takes a part and go to the next dish or to the stand.
   - Otherwise, the client waits until the Employee refill the dish.
4. When an employee is arriving at a dish and try to refill it:
   - The employee behavior uses a ```synchronized``` method that makes the employee until the component is no longer used by the current user client.
   - He refills the component and notify it to clients.
5. When a client is arriving to the stand:
   - If the boolean variable ```chiefAvailable``` is set to ```True```, the food of a client can be cooked and the variable is set to ```False```.
   - During this time, if another client arrives to the stand, he waits until the chief is free again.
   - When the chief has finished to cook the client food, he will notify all the waiting clients.

## Contributors

- [Enzo LEROYER](enzo.leroyer@etudiant.univ-rennes.fr)
- [Théo DULUARD](theo.duluard@etudiant.univ-rennes.fr)