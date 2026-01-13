package datastructure;

public class SparseTable {

    private int[][] stMin;
    private int[][] stMax;
    private int[] log2;

    public SparseTable(int[] arr) {
        int n = arr.length;
        int k = (int) (Math.log(n) / Math.log(2)) + 1;

        stMin = new int[n][k];
        stMax = new int[n][k];
        log2 = new int[n + 1];

        for (int i = 0; i < n; i++) {
            stMin[i][0] = arr[i];
            stMax[i][0] = arr[i];
        }

        for (int i = 2; i <= n; i++) {
            log2[i] = log2[i / 2] + 1;
        }

        for (int j = 1; j < k; j++) {
            for (int i = 0; i + (1 << j) <= n; i++) {
                stMin[i][j] = Math.min(stMin[i][j - 1], stMin[i + (1 << (j - 1))][j - 1]);
                stMax[i][j] = Math.max(stMax[i][j - 1], stMax[i + (1 << (j - 1))][j - 1]);
            }
        }
    }

    public int rangeMin(int l, int r) {
        int len = r - l + 1;
        int j = log2[len];
        return Math.min(stMin[l][j], stMin[r - (1 << j) + 1][j]);
    }

    public int rangeMax(int l, int r) {
        int len = r - l + 1;
        int j = log2[len];
        return Math.max(stMax[l][j], stMax[r - (1 << j) + 1][j]);
    }
}
