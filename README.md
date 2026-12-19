# LifeLine: Blood Donor and Emergency Matching System

LifeLine is a Java Swing desktop application built for my **CS216 Data Structures & Algorithms** semester project. In medical emergencies, finding a matching blood donor quickly saves lives—LifeLine streamlines this by managing donor records, prioritizing urgent blood requests, locating nearby matching donors, and calculating the shortest road route to the hospital.

Every data structure and algorithm in this project is implemented **from scratch in Java** without relying on built-in collection libraries.

## Key Features
* **Donor Management:** Register, update, and delete donors while maintaining a personal donation history for each donor.
* **Fast Search & Lookup:** Search donors by ID, name, phone number, or blood group.
* **Blood Request Module:** Submit blood requests with blood group and urgency levels.
* **Emergency Priority Handling:** Serves critical requests (accidents, surgeries) first using a Min-Heap, while standard requests wait in FIFO order.
* **Nearest Donor & Route Finder:** Finds nearby matching donors and computes the shortest path to the hospital across a weighted city road network.
* **Undo Last Action:** Quickly reverse an accidental request or donor entry.
* **Sorting & Charges Calculator:** Sort donor lists by name or distance, and evaluate lab/test charges using stack-based expression conversion.

## Data Structures & Algorithms Used
| Data Structure / Algorithm | Application in LifeLine |
| :--- | :--- |
| **Singly Linked List** | Donation history per donor and the hospital list in request forms |
| **Stack (Linked-List)** | Undo last action module; Infix-to-Postfix/Prefix conversion & evaluation for test charges |
| **Queue (Linked-List)** | FIFO waiting line for normal (non-urgent) blood requests |
| **Min-Heap (Priority Queue)** | Emergency request triage (Urgency 1 = highest priority) |
| **Binary Search Tree (BST)** | Storing and displaying blood request records by Request ID |
| **AVL Tree** | Self-balancing storage for Donor IDs to keep lookups fast at scale |
| **Graph (Adjacency List)** | City map of areas and hospitals with BFS, DFS, and Dijkstra's algorithm for shortest routes |
| **Hash Table (Chaining)** | Instant donor lookup by phone number |
| **Searching & Sorting** | Linear search (name), Binary search (ID), Bubble sort, Merge sort (name), and Quick sort (distance) |

## Tech Stack
* **Language:** Java
* **GUI:** Java Swing
* **Core Focus:** Custom Data Structures & Algorithms (CS216)

## License
This project is licensed under the MIT License.
