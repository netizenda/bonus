package mst;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Graph g = new Graph(6);

        g.addEdge(0, 1, 4);
        g.addEdge(0, 2, 4);
        g.addEdge(1, 2, 2);
        g.addEdge(1, 0, 4);
        g.addEdge(2, 3, 3);
        g.addEdge(2, 5, 2);
        g.addEdge(2, 4, 4);
        g.addEdge(3, 4, 3);
        g.addEdge(5, 4, 3);

        KruskalMST kruskal = new KruskalMST();
        List<Edge> mst = kruskal.buildMST(g);

        System.out.println("Initial MST:");
        int total = 0;
        for (Edge e : mst) {
            System.out.println(e);
            total += e.weight;
        }
        System.out.println("Total weight = " + total);

        Edge removedEdge = mst.get(2);
        System.out.println("\nRemoved edge: " + removedEdge);
        mst.remove(removedEdge);

        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < g.V; i++) adj.put(i, new ArrayList<>());
        for (Edge e : mst) {
            adj.get(e.src).add(e.dest);
            adj.get(e.dest).add(e.src);
        }

        boolean[] visited = new boolean[g.V];
        List<Integer> compA = new ArrayList<>();
        dfs(removedEdge.src, adj, visited, compA);
        List<Integer> compB = new ArrayList<>();
        for (int i = 0; i < g.V; i++)
            if (!visited[i]) dfs(i, adj, visited, compB);

        System.out.println("\nComponents after removal:");
        System.out.println("Component A: " + compA);
        System.out.println("Component B: " + compB);

        Edge replacement = null;
        int minWeight = Integer.MAX_VALUE;
        for (Edge e : g.getEdges()) {
            if ((compA.contains(e.src) && compB.contains(e.dest)) ||
                    (compB.contains(e.src) && compA.contains(e.dest))) {
                if (e.weight < minWeight) {
                    minWeight = e.weight;
                    replacement = e;
                }
            }
        }

        System.out.println("\nReplacement edge found: " + replacement);
        mst.add(replacement);

        total = 0;
        System.out.println("\nNew MST:");
        for (Edge e : mst) {
            System.out.println(e);
            total += e.weight;
        }
        System.out.println("Total weight = " + total);
    }

    static void dfs(int node, Map<Integer, List<Integer>> adj, boolean[] visited, List<Integer> comp) {
        visited[node] = true;
        comp.add(node);
        for (int nei : adj.get(node))
            if (!visited[nei]) dfs(nei, adj, visited, comp);
    }
}
