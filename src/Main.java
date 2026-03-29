import java.util.*;

public class Main {
    static List<List<String>> goodA = new ArrayList<>();
    static List<List<String>> goodB = new ArrayList<>();

    // Generate all partitions of a string
    static void generatePartitions(String s, int pos, List<String> current, List<List<String>> all) {
        if (pos == s.length()) {
            all.add(new ArrayList<>(current));
            return;
        }

        for (int i = pos + 1; i <= s.length(); i++) {
            current.add(s.substring(pos, i));
            generatePartitions(s, i, current, all);
            current.remove(current.size() - 1);
        }
    }

    public static int getAndPrintPartitions(int N, String A, String B) {
        goodA.clear();
        goodB.clear();

        List<List<String>> partsA = new ArrayList<>();
        List<List<String>> partsB = new ArrayList<>();

        generatePartitions(A, 0, new ArrayList<>(), partsA);
        generatePartitions(B, 0, new ArrayList<>(), partsB);

        for (List<String> pa : partsA) {
            for (List<String> pb : partsB) {
                if (pa.size() != pb.size()) continue;

                boolean valid = true;
                for (int i = 0; i < pa.size(); i++) {
                    if (pa.get(i).compareTo(pb.get(i)) >= 0) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    goodA.add(pa);
                    goodB.add(pb);
                }
            }
        }
        return goodA.size();
    }

    public static void main(String[] args) {
//        Scanner scan = new Scanner(System.in);
//        int N = Integer.parseInt(scan.nextLine().trim());
//        String A = scan.nextLine();
//        String B = scan.nextLine();
//
//        int count = getAndPrintPartitions(N, A, B);
//        System.out.println("Total = " + count);
        int[] d = {1,3};
        int[] r = {2,2};
//        long l = new Solution().minimumTime(d, r);
//        System.out.println(l);
    }
}