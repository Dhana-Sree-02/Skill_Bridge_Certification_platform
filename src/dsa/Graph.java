package dsa;

import exceptions.PrerequisiteCycleException;
import java.util.*;

public class Graph {

    private Map<Integer, List<Integer>> graph = new HashMap<>();

    public Map<Integer, List<Integer>> getAdjacencyList() {
        return graph;
    }

    public void addEdge(int source, int destination) throws PrerequisiteCycleException {
        // Temporarily add edge
        graph.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);

        // Check for cycle
        if (hasCycle()) {
            // Revert changes
            graph.get(source).remove((Integer) destination);
            throw new PrerequisiteCycleException("Prerequisite cycle detected between Course " + source + " and Course " + destination);
        }
    }

    public boolean hasCycle() {
        Set<Integer> visited = new HashSet<>();
        Set<Integer> recStack = new HashSet<>();

        for (int node : graph.keySet()) {
            if (hasCycleUtil(node, visited, recStack)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasCycleUtil(int node, Set<Integer> visited, Set<Integer> recStack) {
        if (recStack.contains(node)) {
            return true;
        }
        if (visited.contains(node)) {
            return false;
        }

        visited.add(node);
        recStack.add(node);

        List<Integer> neighbors = graph.getOrDefault(node, Collections.emptyList());
        for (int neighbor : neighbors) {
            if (hasCycleUtil(neighbor, visited, recStack)) {
                return true;
            }
        }

        recStack.remove(node);
        return false;
    }

    public List<Integer> bfs(int start) {
        List<Integer> path = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            path.add(node);

            for (int neighbor : graph.getOrDefault(node, Collections.emptyList())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return path;
    }

    public List<Integer> dfs(int start) {
        List<Integer> path = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        dfsUtil(start, visited, path);
        return path;
    }

    private void dfsUtil(int node, Set<Integer> visited, List<Integer> path) {
        visited.add(node);
        path.add(node);

        for (int neighbor : graph.getOrDefault(node, Collections.emptyList())) {
            if (!visited.contains(neighbor)) {
                dfsUtil(neighbor, visited, path);
            }
        }
    }

    public void clear() {
        graph.clear();
    }
}