package service;

import dsa.Dijkstra;

public class PathOptimizer {

    private Dijkstra dijkstra;

    public PathOptimizer() {
        dijkstra = new Dijkstra(5);
    }

    public void optimize() {
        dijkstra.addEdge(0, 1, 2);
        dijkstra.addEdge(1, 2, 3);
        dijkstra.addEdge(2, 3, 4);
        dijkstra.addEdge(3, 4, 2);

        int[] distances = dijkstra.shortestPath(0);
        System.out.println("\n--- Dijkstra Path Optimization (From Node 0) ---");
        for (int i = 0; i < distances.length; i++) {
            System.out.println("Shortest distance to node " + i + " is: " + (distances[i] == Integer.MAX_VALUE ? "INF" : distances[i]));
        }
    }
}