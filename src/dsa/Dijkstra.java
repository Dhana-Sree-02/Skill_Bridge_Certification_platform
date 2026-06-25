package dsa;

import java.util.*;

public class Dijkstra {

    private int vertices;
    private int[][] graph;

    public Dijkstra(int vertices) {
        this.vertices = vertices;
        graph = new int[vertices][vertices];
    }

    public void addEdge(int source, int destination, int weight) {
        if (source >= 0 && source < vertices && destination >= 0 && destination < vertices) {
            graph[source][destination] = weight;
            graph[destination][source] = weight;
        }
    }

    public int[] shortestPath(int source) {
        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];
        int[] parent = new int[vertices];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        distance[source] = 0;

        for (int count = 0; count < vertices - 1; count++) {
            int u = minDistance(distance, visited);
            if (u == -1) break;

            visited[u] = true;

            for (int v = 0; v < vertices; v++) {
                if (!visited[v] && graph[u][v] != 0 && distance[u] != Integer.MAX_VALUE
                        && distance[u] + graph[u][v] < distance[v]) {
                    distance[v] = distance[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }
        return distance;
    }

    public List<Integer> getPath(int source, int destination) {
        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];
        int[] parent = new int[vertices];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        distance[source] = 0;

        for (int count = 0; count < vertices - 1; count++) {
            int u = minDistance(distance, visited);
            if (u == -1) break;

            visited[u] = true;

            for (int v = 0; v < vertices; v++) {
                if (!visited[v] && graph[u][v] != 0 && distance[u] != Integer.MAX_VALUE
                        && distance[u] + graph[u][v] < distance[v]) {
                    distance[v] = distance[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }

        List<Integer> path = new ArrayList<>();
        if (distance[destination] == Integer.MAX_VALUE) {
            return path; // No path
        }

        int curr = destination;
        while (curr != -1) {
            path.add(0, curr);
            curr = parent[curr];
        }
        return path;
    }

    private int minDistance(int[] distance, boolean[] visited) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < vertices; v++) {
            if (!visited[v] && distance[v] <= min) {
                min = distance[v];
                minIndex = v;
            }
        }
        return minIndex;
    }
}