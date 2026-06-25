package dsa;

import java.util.*;

public class DFS {

    public List<Integer> traverse(Map<Integer, List<Integer>> adjList, int start) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        dfs(adjList, start, visited, result);
        return result;
    }

    private void dfs(Map<Integer, List<Integer>> adjList, int node, Set<Integer> visited, List<Integer> result) {
        visited.add(node);
        result.add(node);

        for (int neighbor : adjList.getOrDefault(node, Collections.emptyList())) {
            if (!visited.contains(neighbor)) {
                dfs(adjList, neighbor, visited, result);
            }
        }
    }
}