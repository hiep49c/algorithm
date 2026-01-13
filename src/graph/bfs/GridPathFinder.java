package graph.bfs;

import java.util.*;

public class GridPathFinder {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    
    public static class Point {
        int x, y;
        
        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    
    public static List<Point> findPath(int[][] grid, Point start, Point end) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        Point[][] parent = new Point[rows][cols];
        Queue<Point> queue = new ArrayDeque<>();
        
        queue.offer(start);
        visited[start.x][start.y] = true;
        
        while (!queue.isEmpty()) {
            Point current = queue.poll();
            
            if (current.x == end.x && current.y == end.y) {
                return reconstructPath(parent, start, end);
            }
            
            for (int[] dir : DIRECTIONS) {
                int newX = current.x + dir[0];
                int newY = current.y + dir[1];
                
                if (isValid(newX, newY, rows, cols) && grid[newX][newY] == 0 && !visited[newX][newY]) {
                    visited[newX][newY] = true;
                    parent[newX][newY] = current;
                    queue.offer(new Point(newX, newY));
                }
            }
        }
        
        return new ArrayList<>();
    }
    
    private static boolean isValid(int x, int y, int rows, int cols) {
        return x >= 0 && x < rows && y >= 0 && y < cols;
    }
    
    private static List<Point> reconstructPath(Point[][] parent, Point start, Point end) {
        List<Point> path = new ArrayList<>();
        Point current = end;
        
        while (current != null) {
            path.add(current);
            current = parent[current.x][current.y];
        }
        
        Collections.reverse(path);
        return path;
    }
    
    public static void main(String[] args) {
        int[][] grid = {
            {0, 0, 1, 0, 0},
            {0, 1, 0, 0, 0},
            {0, 0, 1, 0, 0},
            {1, 0, 0, 0, 1}
        };
        
        Point start = new Point(0, 0);
        Point end = new Point(2, 4);
        
        List<Point> path = findPath(grid, start, end);
        
        if (!path.isEmpty()) {
            System.out.println("Đường đi tìm được:");
            for (Point p : path) {
                System.out.println("(" + p.x + ", " + p.y + ")");
            }
        } else {
            System.out.println("Không tìm thấy đường đi");
        }
    }
}