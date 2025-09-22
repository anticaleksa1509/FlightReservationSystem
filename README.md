This project was developed as part of the *Applied Distributed Systems* course (RAF, 2024/2025).  
The goal is to implement a **distributed system for flight ticket reservation and payment** using **RPC (RMI or gRPC)** and **Socket servers** in Java.

---

##  Project Overview
The system simulates interactions between:
- **Airline companies** (e.g., Air Serbia, WizzAir, Lufthansa, KLM)  
- **Agents** (intermediaries between clients and multiple airlines)  
- **Clients** (manual and automated)  

---

##  Key Features
- **Flight management**  
  - Each flight has a code, departure/arrival airports, airline, date, and time.  
  - Dynamic ticket prices: prices increase as seats become limited (e.g., every 5 seats).  

- **Reservations via RPC**  
  - Clients book flights by specifying origin, destination, date, number of passengers, and return flights.  
  - Airlines guarantee reservation for a limited period (e.g., 24h) but not the ticket price.  

- **Payment process**  
  - At payment request, the airline returns the *current* ticket price.  
  - If the reservation expired or no seats remain, the request is rejected.  

- **Agents as intermediaries**  
  - Clients can contact agents who compare offers from multiple airlines.  
  - Agents send concurrent RPC requests (up to 3 at once) to airlines and return the best option.  
  - Agents apply discounts from airlines and add their own commission.  

- **Real-time price updates**  
  - Airlines maintain **Socket servers** to broadcast updated ticket prices to agents.  
  - Implemented using **KryoNet** and the **Reactor pattern (select)**.  

- **Revenue reporting**  
  - Airlines and agents track daily profits and report them via RPC to a simulated Tax Authority service.  

- **Simulation**  
  - Supports multiple manual clients (interactive reservation and payment).  
  - Automatic clients (threads) generate random reservations and payments.  
  - Configurable parameters: number of flights, companies, agents, auto clients, simulation days.  

---

## Tech Stack
- **Java**  
- **RPC (RMI / gRPC)**  
- **Sockets (KryoNet, Reactor pattern)**  
- **Concurrency (ExecutorService, multithreading, synchronization)**  

---

##  Learning Objectives
- Applying concepts of distributed systems (RPC, sockets, concurrency).  
- Implementing fault-tolerant and scalable communication between distributed components.  
- Practicing synchronization and shared variable management in a multi-threaded environment.  
