# MST Edge Replacement

This project demonstrates how to **build a Minimum Spanning Tree (MST)** using **Kruskal’s algorithm**,  
then **remove an edge** and efficiently find a **replacement edge** to reconnect the components while keeping the graph a minimum spanning tree.

---

## Features

Build MST using **Kruskal’s Algorithm**
Display MST edges and total weight
Remove one edge from the MST
Show resulting components after removal
Find the best replacement edge to reconnect components
Display the updated MST and total weight

---

## Algorithm overview

1. Build MST using Kruskal’s algorithm (Union-Find / Disjoint Set).
2. Remove an edge simulates a dynamic change in the tree.
3. Split the MST into two connected components using DFS.
4. Find a replacement edge minimal edge connecting the two components.
5. Rebuild the MST with the replacement edge to maintain minimal weight.

---

## 🏗️ Project Structure

bonus/
├── src/
│ └── main/java/mst/
│ ├── Edge.java 
│ ├── Graph.java 
│ ├── KruskalMST.java 
│ └── Main.java 
└── README.md

---


