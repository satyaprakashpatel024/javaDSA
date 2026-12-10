import java.io.*;
import java.util.*;

public class Closest {

    static class Point implements Comparable<Point> {
        long x, y;
        public Point(long x, long y) { this.x = x; this.y = y; }
        @Override
        public int compareTo(Point o) {
            return this.x == o.x ? Long.signum(this.y - o.y) : Long.signum(this.x - o.x);
        }
    }

    static double minimalDistance(int[] x, int y[]) {
        int n = x.length;
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) points[i] = new Point(x[i], y[i]);
        Arrays.sort(points);
        return findMin(points, 0, n);
    }

    static double findMin(Point[] pts, int l, int r) {
        if (r - l <= 3) return bruteForce(pts, l, r);

        int mid = l + (r - l) / 2;
        long midX = pts[mid].x;
        double d = Math.min(findMin(pts, l, mid), findMin(pts, mid, r));

        List<Point> strip = new ArrayList<>();
        for (int i = l; i < r; i++) {
            if (Math.abs(pts[i].x - midX) < d) strip.add(pts[i]);
        }

        strip.sort((p1, p2) -> Long.compare(p1.y, p2.y));

        for (int i = 0; i < strip.size(); i++) {
            for (int j = i + 1; j < strip.size() && (strip.get(j).y - strip.get(i).y) < d; j++) {
                d = Math.min(d, distance(strip.get(i), strip.get(j)));
            }
        }
        return d;
    }

    static double distance(Point p1, Point p2) {
        return Math.sqrt((p1.x - p2.x)*(p1.x - p2.x) + (p1.y - p2.y)*(p1.y - p2.y));
    }

    static double bruteForce(Point[] pts, int l, int r) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = l; i < r; i++)
            for (int j = i + 1; j < r; j++)
                min = Math.min(min, distance(pts[i], pts[j]));
        return min;
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }
        System.out.printf("%.4f\n", minimalDistance(x, y));
    }
}