import java.util.*;

public class LargestNumber {
    private static String largestNumber(String[] a) {
        // Sort using custom comparator
        Arrays.sort(a, (x, y) -> (y + x).compareTo(x + y));

        // Edge case: if largest is "0"
        if (a[0].equals("0")) {
            return "0";
        }

        // Build result
        StringBuilder result = new StringBuilder();
        for (String num : a) {
            result.append(num);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        String[] a = new String[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.next();
        }
        System.out.println(largestNumber(a));
    }
}

