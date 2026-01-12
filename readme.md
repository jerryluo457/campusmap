# Campus Navigator

**Campus Navigator** is a Java-based web application designed to find optimal walking paths across the University of Wisconsin-Madison campus. It utilizes a custom implementation of **Dijkstra's Algorithm** to calculate shortest paths and determining optimal meeting points for multiple users.

---

## 📖 User Guide

### Prerequisites
* **Java Development Kit (JDK):** Java 17 or higher is required.
* **Terminal/Command Line:** To compile and run the application.

### Installation & Setup
1.  Ensure all source files (`.java`), the data file (`campus.dot`), and the HTML template (`template.html`) are in the same directory.
2.  Open your terminal in this directory.
3.  Compile and run the application using the provided `Makefile`:

    ```bash
    make
    ```

4.  Once the server starts, you will see a message:
    > Starting Campus Navigator Server...
    > Go to: http://localhost:8080/

5.  Open your web browser and navigate to `http://localhost:8080/`.

### Features & Usage

#### 1. Find Shortest Path
Calculates the quickest walking route between two specific buildings.

* **How to use:**
    1.  Locate the **"Start Location"** and **"Destination"** text boxes.
    2.  Enter the exact names of the buildings (e.g., `Union South`, `Computer Sciences and Statistics`).
    3.  Click **"Find Shortest Path"**.
* **Result:** The application displays the ordered list of buildings you must pass through and the total walking time in seconds.

#### 2. Closest Destination From All (Meeting Point)
Finds the best central meeting location for a group of people starting from different places. It identifies the destination that minimizes the *sum* of travel times for everyone.

* **How to use:**
    1.  Locate the **"Closest From All"** section.
    2.  Enter a **comma-separated list** of starting locations in the input field.
        * *Example:* `Memorial Union, Union South, Ogg Residence Hall`
    3.  Click **"Closest From All"**.
* **Result:** The application displays the optimal meeting building and the individual travel times for each person to get there.

---

## ⚙️ Technical Specifications

### Architecture
The application follows a lightweight MVC (Model-View-Controller) pattern:
* **Model (`Backend`, `DijkstraGraph`, `HashtableMap`):** Manages data storage, graph representation, and pathfinding logic.
* **View (`Frontend`, `template.html`):** Generates HTML fragments and renders the user interface.
* **Controller (`WebApp`):** Handles HTTP requests, parses query parameters, and orchestrates the interaction between Frontend and Backend.

### Data Structures

#### 1. Custom Graph Implementation (`DijkstraGraph.java`, `BaseGraph.java`)
* **Representation:** Directed weighted graph using an **Adjacency List**.
* **Nodes:** Stored in a `HashtableMap` for O(1) average access time.
* **Edges:** Directed connections with weights (seconds) stored in lists (`edgesLeaving`, `edgesEntering`) within each Node.
* **Algorithm:** **Dijkstra's Shortest Path Algorithm** uses a `PriorityQueue` of `SearchNode` objects to explore paths by lowest cost first.

#### 2. Custom Hash Map (`HashtableMap.java`)
* **Implementation:** Array of `LinkedList` buckets (Chaining collision resolution).
* **Dynamic Resizing:** Automatically doubles capacity and rehashes all keys when the **Load Factor ≥ 80%**.
* **Key Features:** Custom `put`, `get`, `remove`, and `containsKey` methods implemented from scratch without reliance on `java.util.HashMap`.

### Backend Logic (`Backend.java`)

#### Data Parsing (`loadGraphData`)
* Parses the `campus.dot` file using **Regular Expressions** (`java.util.regex`).
* Pattern used: `\"([^\"]+)\"\s*->\s*\"([^\"]+)\"\s*\[seconds=([\d.]+)\];`
* Extracts `StartNode`, `EndNode`, and `Weight` to build the graph dynamically.

#### Optimization Logic (`getClosestDestinationFromAll`)
* Iterates through **all potential destination nodes** in the graph.
* For every destination, it calculates the shortest path cost from **every start node** in the user's list.
* Aggregates the total time (cost) and returns the destination node with the minimal global sum.

### Frontend Logic (`Frontend.java`)
* **Server-Side Rendering:** Generates raw HTML strings for inputs and result displays.
* **Dynamic Response:**
    * `generateShortestPathResponseHTML`: Returns an `<ol>` (ordered list) of steps.
    * `generateClosestDestinationsFromAllResponseHTML`: Returns a `<ul>` (unordered list) of start locations and the calculated best meeting point.

### File Manifest
| File | Role |
| :--- | :--- |
| `WebApp.java` | Main entry point; runs the HTTP server. |
| `Backend.java` | Bridge between graph logic and UI; parses data. |
| `DijkstraGraph.java` | Core pathfinding logic. |
| `HashtableMap.java` | Custom storage for graph nodes. |
| `Frontend.java` | HTML string generation. |
| `campus.dot` | Graph data (Nodes = Buildings, Edges = Walking paths). |
| `template.html` | Base HTML skeleton for the web page. |