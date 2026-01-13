package datastructure;

public class BinaryIndexedTree {
    //Build	    O(n log n)
    //Update	O(log n)
    //Query	    O(log n)
    //Space 	O(n)
    private int[] tree;
    private int n;

    // 1-based index
    public BinaryIndexedTree(int n) {
        this.n = n;
        tree = new int[n + 1];
    }

    // Build từ mảng ban đầu
    public BinaryIndexedTree(int[] arr) {
        this(arr.length);
        for (int i = 0; i < arr.length; i++) {
            update(i + 1, arr[i]);
        }
    }

    // Cập nhật giá trị tại index i (cộng delta)
    public void update(int i, int delta) {
        while (i <= n) {
            tree[i] += delta;
            i += i & (-i);
        }
    }

    // Tính prefix sum từ 1 → i
    public int prefixSum(int i) {
        int sum = 0;
        while (i > 0) {
            sum += tree[i];
            i -= i & (-i);
        }
        return sum;
    }

    // Tính sum trên đoạn [l, r]
    public int rangeSum(int l, int r) {
        return prefixSum(r) - prefixSum(l - 1);
    }

    static void main() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 0, 0};
        BinaryIndexedTree bit = new BinaryIndexedTree(arr);
        bit.update(7, 1);
        bit.update(8, 1);
        System.out.println(bit.rangeSum(7, 9)); // Output: 6
    }
}
