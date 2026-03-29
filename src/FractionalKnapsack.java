import java.util.Arrays;
import java.util.Scanner;

public class FractionalKnapsack {
    private static double getOptimalValue(int capacity, int[] values, int[] weights) {
        int n = values.length;

        // Create array of items with value/weight ratio
        double[][] items = new double[n][3]; // {value, weight, ratio}

        for (int i = 0; i < n; i++) {
            items[i][0] = values[i];
            items[i][1] = weights[i];
            items[i][2] = (double) values[i] / weights[i];
        }

        // Sort by ratio descending
        Arrays.sort(items, (a, b) -> Double.compare(b[2], a[2]));

        double totalValue = 0.0;

        for (int i = 0; i < n; i++) {
            if (capacity == 0) break;

            double value = items[i][0];
            double weight = items[i][1];

            if (weight <= capacity) {
                // Take full item
                totalValue += value;
                capacity -= weight;
            } else {
                // Take fraction
                totalValue += value * ((double) capacity / weight);
                capacity = 0;
            }
        }

        return totalValue;
    }

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int capacity = scanner.nextInt();
        int[] values = new int[n];
        int[] weights = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
            weights[i] = scanner.nextInt();
        }
        System.out.println(getOptimalValue(capacity, values, weights));
    }
} 
