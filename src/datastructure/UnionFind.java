package datastructure;

public class UnionFind {

    private int[] parent;
    private int[] rank;   // hoặc size

    // Khởi tạo n phần tử: 0..n-1
    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i; // mỗi node là root của chính nó
            rank[i] = 0;
        }
    }

    // Find với Path Compression
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // nén đường đi
        }
        return parent[x];
    }

    // Union by Rank
    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return false; // đã cùng tập
        }

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
        return true;
    }

    // Kiểm tra 2 phần tử có cùng tập không
    public boolean connected(int x, int y) {
        return find(x) == find(y);
    }
}
