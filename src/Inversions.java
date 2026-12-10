import java.util.*;

public class Inversions {
    private static long getNumberOfInversions(int[] a, int[] b, int left, int right) {
        long inv = 0;
        if (right <= left + 1) return 0;
        int ave = (left + right) / 2;
        inv += getNumberOfInversions(a, b, left, ave);
        inv += getNumberOfInversions(a, b, ave, right);

        int i = left, j = ave, k = left;
        while (i < ave && j < right) {
            if (a[i] <= a[j]) {
                b[k++] = a[i++];
            } else {
                b[k++] = a[j++];
                inv += (ave - i);
            }
        }
        while (i < ave) b[k++] = a[i++];
        while (j < right) b[k++] = a[j++];
        for (int idx = left; idx < right; idx++) a[idx] = b[idx];
        return inv;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = scanner.nextInt();
        int[] b = new int[n];
        System.out.println(getNumberOfInversions(a, b, 0, a.length));
    }
}