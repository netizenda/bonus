package mst;

import java.util.*;

public class KruskalMST {
    private int[] parent, rank;

    private int find(int i) {
        if (parent[i] != i)
            parent[i] = find(parent[i]);
        return parent[i];
    }

    private void union(int x, int y) {
        int xRoot = find(x);
        int yRoot = find(y);
        if (rank[xRoot] < rank[yRoot])
            parent[xRoot] = yRoot;
        else if (rank[xRoot] > rank[yRoot])
            parent[yRoot] = xRoot;
        else {
            parent[yRoot] = xRoot;
            rank[xRoot]++;
        }
    }

    public List<Edge> buildMST(Graph graph) {
        List<Edge> mst = new ArrayList<>();
        Collections.sort(graph.edges);
        parent = new int[graph.V];
        rank = new int[graph.V];

        for (int i = 0; i < graph.V; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        for (Edge edge : graph.edges) {
            int x = find(edge.src);
            int y = find(edge.dest);

            if (x != y) {
                mst.add(edge);
                union(x, y);
            }
        }
        return mst;
    }
}
