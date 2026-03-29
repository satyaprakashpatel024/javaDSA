import java.util.*;

public class CarFueling {
    static int computeMinRefills(int dist, int tank, int[] stops) {
        int n = stops.length;

        // Create a new array including start (0) and destination (dist)
        int[] allStops = new int[n + 2];
        allStops[0] = 0;
        for (int i = 0; i < n; i++) {
            allStops[i + 1] = stops[i];
        }
        allStops[n + 1] = dist;

        int numRefills = 0;
        int current = 0;

        while (current <= n) {
            int last = current;

            // Move as far as possible within tank capacity
            while (current <= n && allStops[current + 1] - allStops[last] <= tank) {
                current++;
            }

            // If we didn't move, it's impossible
            if (current == last) {
                return -1;
            }

            // If we haven't reached destination, refill
            if (current <= n) {
                numRefills++;
            }
        }

        return numRefills;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dist = scanner.nextInt();
        int tank = scanner.nextInt();
        int n = scanner.nextInt();
        int[] stops = new int[n];
        for (int i = 0; i < n; i++) {
            stops[i] = scanner.nextInt();
        }

        System.out.println(computeMinRefills(dist, tank, stops));
    }
}
