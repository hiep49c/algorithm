package util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MathUtils {
    // arry int.

    // sort + => đầu mảng, - > cuối mảng.

    int[] arr;

    MathUtils(int[] arr) {
        this.arr = arr;
        int len = arr.length;

        int[] arrLeft = new int[len];
        int l = 0, r = 0;
        int[] arrright = new int[len];

        for (int i = 0; i < len; i++) {
            if (arr[i] > 0) {
                arrright[r++] = arr[i];
            } else {
                arrLeft[l++] = arr[i];
            }
        }
// l = leng left
// r = leng right

    }

    public static void partition(int[] a) {
        int l = 0, r = a.length - 1;
        while (l < r) {
            while (l < r && a[l] < 0) l++;
            while (l < r && a[r] >= 0) r--;

            if (l < r) {
                int tmp = a[l];
                a[l] = a[r];
                a[r] = tmp;

            }
        }
    }

    static void main() {
        int[] a = {1, 2, -3, 4, -5, 6, -7, 8, -9, 10};
        partition(a);
        System.out.println(a);
    }


    public static List<int[]> allPairs(int[] a, int k) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        List<int[]> res = new ArrayList<>();

        for (int i = 0; i < a.length; i++) {
            int need = k - a[i];

            if (map.containsKey(need)) {
                for (int idx : map.get(need)) {
                    res.add(new int[]{idx, i});
                }
            }

            map.computeIfAbsent(a[i], x -> new ArrayList<>()).add(i);
        }
        return res;
    }
}
