import java.io.*;
import java.util.*;

public class Sorting {
    private static Random random = new Random();

    private static int[] partition3(int[] a, int l, int r) {
        int x = a[l];
        int lt = l;
        int i = l;
        int gt = r;
        while (i <= gt) {
            if (a[i] < x) {
                int t = a[lt]; a[lt] = a[i]; a[i] = t;
                lt++; i++;
            } else if (a[i] > x) {
                int t = a[gt]; a[gt] = a[i]; a[i] = t;
                gt--;
            } else {
                i++;
            }
        }
        return new int[]{lt, gt};
    }

    private static void randomizedQuickSort(int[] a, int l, int r) {
        if (l >= r) return;
        int k = random.nextInt(r - l + 1) + l;
        int t = a[l]; a[l] = a[k]; a[k] = t;

        int[] m = partition3(a, l, r);
        randomizedQuickSort(a, l, m[0] - 1);
        randomizedQuickSort(a, m[1] + 1, r);
    }

    public static void main(String[] args) {
        FastScanner scanner = new FastScanner(System.in);
        int n = scanner.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = scanner.nextInt();
        randomizedQuickSort(a, 0, n - 1);
        for (int i = 0; i < n; i++) System.out.print(a[i] + " ");
    }

    static class FastScanner {
        BufferedReader br; StringTokenizer st;
        FastScanner(InputStream stream) { br = new BufferedReader(new InputStreamReader(stream)); }
        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try { st = new StringTokenizer(br.readLine()); } catch (Exception e) {}
            }
            return st.nextToken();
        }
        int nextInt() { return Integer.parseInt(next()); }
    }
}