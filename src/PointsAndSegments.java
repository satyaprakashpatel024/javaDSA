import java.util.*;

public class PointsAndSegments {

    private static int[] fastCountSegments(int[] starts, int[] ends, int[] points) {
        int[] cnt = new int[points.length];
        List<Event> events = new ArrayList<>();

        for (int start : starts) events.add(new Event(start, 1, 0));
        for (int i = 0; i < points.length; i++) events.add(new Event(points[i], 2, i));
        for (int end : ends) events.add(new Event(end, 3, 0));

        // Sort events: primary by coordinate, secondary by type (start < point < end)
        Collections.sort(events);

        int coverage = 0;
        for (Event e : events) {
            if (e.type == 1) coverage++;
            else if (e.type == 3) coverage--;
            else cnt[e.index] = coverage;
        }
        return cnt;
    }

    static class Event implements Comparable<Event> {
        int coord, type, index;
        Event(int c, int t, int i) { coord = c; type = t; index = i; }

        @Override
        public int compareTo(Event other) {
            if (this.coord != other.coord) return this.coord - other.coord;
            return this.type - other.type;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[] starts = new int[n];
        int[] ends = new int[n];
        int[] points = new int[m];
        for (int i = 0; i < n; i++) {
            starts[i] = scanner.nextInt();
            ends[i] = scanner.nextInt();
        }
        for (int i = 0; i < m; i++) points[i] = scanner.nextInt();

        int[] cnt = fastCountSegments(starts, ends, points);
        for (int x : cnt) System.out.print(x + " ");
    }
}