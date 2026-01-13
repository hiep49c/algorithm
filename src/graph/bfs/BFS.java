package graph.bfs;

import java.util.*;

public class BFS {
    
    public static List<Integer> bfs(List<List<Integer>> graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();
        
        queue.offer(start);
        visited[start] = true;
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            result.add(current);
            
            for (int neighbor : graph.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        
        return result;
    }
    
    public static int shortestPath(List<List<Integer>> graph, int start, int target) {
        if (start == target) return 0;
        
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new ArrayDeque<>();
        int[] distance = new int[graph.size()];
        
        queue.offer(start);
        visited[start] = true;
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            
            for (int neighbor : graph.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    distance[neighbor] = distance[current] + 1;
                    
                    if (neighbor == target) {
                        return distance[neighbor];
                    }
                    
                    queue.offer(neighbor);
                }
            }
        }
        
        return -1;
    }
    
    public static void main(String[] args) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            graph.add(new ArrayList<>());
        }
        
        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(1).add(3);
        graph.get(1).add(4);
        graph.get(2).add(4);
        graph.get(3).add(5);
        graph.get(4).add(5);
        
        System.out.println("BFS traversal from vertex 0: " + bfs(graph, 0));
        System.out.println("Shortest path from 0 to 5: " + shortestPath(graph, 0, 5));
    }
}