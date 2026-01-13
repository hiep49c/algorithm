package datastructure;

public class SegmentTree {

    private int[] sumTree, minTree, maxTree;
    private int n;

    public SegmentTree(int[] arr) {
        n = arr.length;
        sumTree = new int[4 * n];
        minTree = new int[4 * n];
        maxTree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    private void build(int[] arr, int node, int l, int r) {
        if (l == r) {
            sumTree[node] = minTree[node] = maxTree[node] = arr[l];
            return;
        }
        int mid = (l + r) / 2;
        build(arr, node * 2 + 1, l, mid);
        build(arr, node * 2 + 2, mid + 1, r);

        sumTree[node] = sumTree[node * 2 + 1] + sumTree[node * 2 + 2];
        minTree[node] = Math.min(minTree[node * 2 + 1], minTree[node * 2 + 2]);
        maxTree[node] = Math.max(maxTree[node * 2 + 1], maxTree[node * 2 + 2]);
    }

    public int querySum(int ql, int qr) {
        return querySum(0, 0, n - 1, ql, qr);
    }

    private int querySum(int node, int l, int r, int ql, int qr) {
        if (qr < l || ql > r) return 0;
        if (ql <= l && r <= qr) return sumTree[node];
        int mid = (l + r) / 2;
        return querySum(node * 2 + 1, l, mid, ql, qr)
                + querySum(node * 2 + 2, mid + 1, r, ql, qr);
    }

    public int queryMin(int ql, int qr) {
        return queryMin(0, 0, n - 1, ql, qr);
    }

    private int queryMin(int node, int l, int r, int ql, int qr) {
        if (qr < l || ql > r) return Integer.MAX_VALUE;
        if (ql <= l && r <= qr) return minTree[node];
        int mid = (l + r) / 2;
        return Math.min(
                queryMin(node * 2 + 1, l, mid, ql, qr),
                queryMin(node * 2 + 2, mid + 1, r, ql, qr)
        );
    }

    public int queryMax(int ql, int qr) {
        return queryMax(0, 0, n - 1, ql, qr);
    }

    private int queryMax(int node, int l, int r, int ql, int qr) {
        if (qr < l || ql > r) return Integer.MIN_VALUE;
        if (ql <= l && r <= qr) return maxTree[node];
        int mid = (l + r) / 2;
        return Math.max(
                queryMax(node * 2 + 1, l, mid, ql, qr),
                queryMax(node * 2 + 2, mid + 1, r, ql, qr)
        );
    }
}
