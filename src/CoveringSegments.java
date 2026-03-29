import java.util.*;

public class CoveringSegments {

    private static int[] optimalPoints(Segment[] segments) {
        // Step 1: Sort segments by their end points
        Arrays.sort(segments, Comparator.comparingInt(s -> s.end));

        List<Integer> result = new ArrayList<>();

        int i = 0;
        while (i < segments.length) {
            // Step 2: Pick the end of current segment
            int point = segments[i].end;
            result.add(point);

            // Step 3: Skip all segments covered by this point
            while (i < segments.length && segments[i].start <= point) {
                i++;
            }
        }

        // Step 4: Convert List to array
        int[] points = new int[result.size()];
        for (int j = 0; j < result.size(); j++) {
            points[j] = result.get(j);
        }

        return points;
    }
    private static class Segment {
        int start, end;

        Segment(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Segment[] segments = new Segment[n];
        for (int i = 0; i < n; i++) {
            int start, end;
            start = scanner.nextInt();
            end = scanner.nextInt();
            segments[i] = new Segment(start, end);
        }
        int[] points = optimalPoints(segments);
        System.out.println(points.length);
        for (int point : points) {
            System.out.print(point + " ");
        }
    }
}
 
