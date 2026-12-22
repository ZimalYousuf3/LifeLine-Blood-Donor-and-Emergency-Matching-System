<h1 align="center">LifeLine</h1>
<h3 align="center">Blood Donor and Emergency Matching System</h3>

<p align="center">
  A Java Swing desktop app that stores donors, serves the most urgent blood request first,<br>
  finds nearby donors with the matching blood group, and shows the shortest road route to the hospital.
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white">
  <img alt="GUI" src="https://img.shields.io/badge/GUI-Java%20Swing-14966E?style=flat-square">
  <img alt="Course" src="https://img.shields.io/badge/Course-CS216%20DSA-CE203E?style=flat-square">
  <img alt="Built from scratch" src="https://img.shields.io/badge/Collections-built%20from%20scratch-0A5442?style=flat-square">
  <img alt="License" src="https://img.shields.io/badge/License-MIT-0093A8?style=flat-square">
</p>

---

## Table of Contents

- [About the Project](#about-the-project)
- [Screenshots](#screenshots)
- [Features](#features)
- [Data Structures and Algorithms](#data-structures-and-algorithms)
- [How It Works](#how-it-works)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Using the App](#using-the-app)
- [Limitations and Future Work](#limitations-and-future-work)
- [Author](#author)
- [License](#license)

## About the Project

In an emergency, families lose precious time searching for a matching blood donor. Urgent requests also wait in the same line as normal ones, and paper records are slow to search.

**LifeLine** solves this by:

- keeping all donor records in one place,
- serving critical requests before normal ones,
- finding nearby donors with the same blood group, and
- drawing the shortest road route from the donor to the hospital.

This is the semester project for **CS216 Data Structures and Algorithms**. Every data structure and algorithm is **written from scratch in Java**. The project uses **no** built-in `LinkedList`, `Stack`, `Queue`, `PriorityQueue` or `HashMap`, and no `java.util` collections at all. Only plain arrays and Swing (for the interface) are used.

## Screenshots

| Dashboard | Donors |
|---|---|
| ![Dashboard](docs/screenshots/dashboard.png) | ![Donors](docs/screenshots/donors.png) |
| **Requests** | **Map and Route Finder** |
| ![Requests](docs/screenshots/requests.png) | ![Map](docs/screenshots/map.png) |

## Features

**Dashboard**
- Live numbers: total donors, critical requests, normal requests, hospitals
- Donor count for every blood group
- The next critical request to serve

**Donors**
- Add and delete donors (duplicate ID or phone number is rejected)
- Record donations and view each donor's donation history
- Search by ID, name, phone number or blood group
- Sort by ID, name or distance
- Undo the last action

**Requests**
- Add a blood request with blood group, hospital and urgency level (1 to 5)
- Urgency 1 or 2 is **critical** and is served first, urgency 3 to 5 waits in a line
- Serve Next, search by request ID, cancel a request, undo
- Charges calculator for test charges, for example `(500+200)*2`

**Map and Route Finder**
- City map with areas, hospitals and roads in km
- Finds donors with the matching blood group, nearest first
- Highlights the shortest route to the hospital in red
- Lists every area connected to the hospital

## Data Structures and Algorithms

| Concept | Classes | Where it is used | Why |
|---|---|---|---|
| Singly Linked List | `ListNode`, `MyLinkedList` | Donation history of each donor, hospital list in the request form | Dates keep growing, and a list is easy to extend |
| Stack (linked list) | `MyStack` | Undo, and the charges calculator | Last action must be undone first (LIFO) |
| Queue (linked list) | `MyQueue` | Normal (non-urgent) request line | First come, first served (FIFO) |
| Min-Heap (linked list) | `HeapNode`, `MinHeap` | Critical requests, urgency 1 is served first | The most urgent request is always at the front |
| Binary Search Tree | `BSTNode`, `BST` | All request records by Request ID | Fast search, and inorder gives a sorted list |
| AVL Tree | `AVLNode`, `AVLTree` | All donors by Donor ID | Rotations keep it balanced, so search stays fast |
| Graph (adjacency list) | `Node`, `Graph` | City map: areas and hospitals are points, roads have km | Models real roads with different lengths |
| BFS | `Graph` | Finds nearby donors, starting from the hospital | Spreads outward and only reaches areas with a road |
| DFS | `Graph` | Lists all connected areas | Visits every reachable point |
| Dijkstra | `Graph` | Shortest road route in km | Adds up distances, unlike BFS which only counts roads |
| Hash Table (chaining) | `HashNode`, `HashTable` | Instant donor lookup by phone number | Jumps straight to the slot, grows when too full |
| Searching | `Searching` | Linear search by name, binary search by ID | Binary search needs a sorted list and is much faster |
| Sorting | `Sorting` | Bubble sort (ID), merge sort (name), quick sort (distance) | Each sort is used where it fits best |
| Expression conversion | `ExpressionConverter` | Infix to postfix and prefix, postfix evaluation | Operators wait on a stack until they can be used |

**Details worth knowing**

- **AVL tree:** all four rotations (left-left, right-right, left-right, right-left) with height updates on insert and delete.
- **Hash table:** `hash = phone mod table size`, collisions are handled with chaining, and the table rehashes to the next prime size when the load factor goes above 1.
- **BST:** insert, delete (three cases), search, and inorder, preorder and postorder traversals.
- **Min-Heap:** the heap order is kept in a linked list using index math (parent at `(i - 1) / 2`, children at `2i + 1` and `2i + 2`), with heapify up and heapify down.
- **Dijkstra:** array version, and it returns both the route text and the list of points that the map draws.

## How It Works

```mermaid
flowchart LR
    A[Donor registers] --> B[AVL tree and hash table]
    C[Request added] --> D[Saved in BST]
    C --> E{Urgency 1 or 2?}
    E -- Yes --> F[Min-Heap]
    E -- No --> G[Queue]
    F --> H[Serve Next]
    G --> H
    H --> I[BFS finds nearby donors]
    I --> J[Dijkstra gives the shortest route]
```

1. A donor registers and is stored in the **AVL tree** and the **hash table**.
2. A request is saved in the **BST**. Critical requests go to the **heap**, normal requests go to the **queue**.
3. **Serve Next** takes from the heap first, then from the queue.
4. On the map, **BFS** walks outward from the hospital and collects donors with the same blood group.
5. **Dijkstra** gives each donor's distance in km, and **quick sort** puts the nearest donor first.
6. A mistake can be reversed with **Undo**, which pops the **stack**.

## Project Structure

```
LifeLine-Blood-Donor-and-Emergency-Matching-System/
├── src/
│   ├── Main.java
│   ├── model/          Donor, Request, Hospital, DataStore
│   ├── structures/     ListNode, MyLinkedList, MyStack, MyQueue, HeapNode, MinHeap,
│   │                   BSTNode, BST, AVLNode, AVLTree, Node, Graph, HashNode, HashTable
│   ├── algorithms/     Searching, Sorting, ExpressionConverter
│   └── gui/            MainFrame, Theme, Card, DashboardPanel, DonorPanel,
│                       RequestPanel, MapPanel, MapCanvas
├── docs/screenshots/
├── .gitignore
├── LICENSE
└── README.md
```

| Folder | Purpose |
|---|---|
| `model` | The real-life objects (donor, request, hospital) and `DataStore`, which holds every structure so all screens share the same data |
| `structures` | The data structures, written by hand |
| `algorithms` | Searching, sorting and expression conversion |
| `gui` | The Swing screens and the visual theme |

## Getting Started

### Requirements

- Java Development Kit (JDK) **8 or later**

### Run from the command line

```bash
git clone https://github.com/ZimalYousuf3/LifeLine-Blood-Donor-and-Emergency-Matching-System.git
cd LifeLine-Blood-Donor-and-Emergency-Matching-System/src
javac Main.java
java Main
```

### Run from VS Code

1. Open the project folder in VS Code (with the Extension Pack for Java).
2. Open `src/Main.java`.
3. Click **Run** above the `main` method.

### Demo data

The app starts with a few sample donors and requests so that every page has something to show. To start with empty data, open `src/Main.java` and change:

```java
static final boolean LOAD_DEMO_DATA = true;   // set to false for an empty start
```

## Using the App

| Page | What to try |
|---|---|
| **Dashboard** | Check the live numbers and the next critical request |
| **Donors** | Add a donor, search it four ways, sort the table, record a donation, then undo |
| **Requests** | Add a critical request (urgency 1) and a normal one (urgency 5), then click **Serve Next** and watch the order |
| **Map** | Choose a hospital and a blood group, click **Find Donors**, then click a donor to see the red route |

Notes: a phone number must be 10 to 15 digits, and the **Distance** of a donor is updated to the real road distance whenever you run **Find Donors**.

## Limitations and Future Work

- Data is kept in memory and is not saved when the app is closed. Saving to a file or database is the next step.
- Blood groups are matched exactly (for example, O- needs O-). Real compatibility rules are not included.
- Plain arrays have fixed sizes in the screens (200 donors and 300 requests).
- The heap is stored in a linked list, so it is slower than an array heap. This is fine for small data.
- Editing an existing donor is not available yet.
- The map has six fixed points. A larger or editable map is a possible improvement.

## Author

**Zimal Yousuf**
BSCS 3rd Semester

- GitHub: [@ZimalYousuf3](https://github.com/ZimalYousuf3)
- Email: zimalyousuf0301@gmail.com

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
