import java.util.*;

public class SeatSureActivitySelection {

    // ============================================================
    // 1. Arrays-first O(n log n) greedy
    // ============================================================
    /**
     * Maximum number of non-overlapping intervals.
     * Classical activity selection.
     *
     * Time  : O(n log n)  – dominated by the sort
     * Space : O(1) extra  (in-place sort of the given array)
     */
    public static int maxNonOverlapping(int[][] slots) {
        if (slots == null || slots.length == 0) return 0;
        if (slots.length == 1) return 1;

        // Sort by finish time ascending.  Tie-break on start time is optional but keeps order stable.
        Arrays.sort(slots, (a, b) -> {
            if (a[1] != b[1]) return Integer.compare(a[1], b[1]);
            return Integer.compare(a[0], b[0]);
        });

        int count = 1;
        int lastEnd = slots[0][1];

        for (int i = 1; i < slots.length; i++) {
            // Back-to-back is allowed: start >= lastEnd
            if (slots[i][0] >= lastEnd) {
                count++;
                lastEnd = slots[i][1];
            }
        }
        return count;
    }

    // ============================================================
    // 2. Collection version (List of int[])
    // ============================================================
    public static int maxNonOverlapping(List<int[]> slots) {
        if (slots == null || slots.isEmpty()) return 0;
        int[][] arr = slots.toArray(new int[0][]);
        return maxNonOverlapping(arr);
    }

    // ============================================================
    // 3. Brute-force (exponential) – only for verification / small n
    // ============================================================
    /** Returns the size of the largest compatible subset.  2^n, use only n ≤ 20. */
    public static int bruteForce(int[][] slots) {
        if (slots == null || slots.length == 0) return 0;
        int n = slots.length;
        int best = 0;
        // enumerate every subset
        for (int mask = 0; mask < (1 << n); mask++) {
            if (isCompatible(slots, mask)) {
                best = Math.max(best, Integer.bitCount(mask));
            }
        }
        return best;
    }

    private static boolean isCompatible(int[][] slots, int mask) {
        List<int[]> chosen = new ArrayList<>();
        for (int i = 0; i < slots.length; i++) {
            if ((mask & (1 << i)) != 0) chosen.add(slots[i]);
        }
        // sort by start so we can check pairwise easily
        chosen.sort(Comparator.comparingInt(a -> a[0]));
        for (int i = 1; i < chosen.size(); i++) {
            if (chosen.get(i)[0] < chosen.get(i - 1)[1]) return false;
        }
        return true;
    }

    // ============================================================
    // Exchange-argument proof sketch (why greedy is optimal)
    // ============================================================
    /*
     * Let G be the set produced by the greedy algorithm (earliest-finish first).
     * Let OPT be any optimal solution.
     *
     * Claim: |G| = |OPT|.
     *
     * Proof idea (exchange argument):
     *   Order both sets by increasing finish time:
     *     G  = g1, g2, …, gk
     *     OPT = o1, o2, …, om   (m ≥ k)
     *
     *   Show by induction that after the i-th selection the greedy
     *   finish time is never later than the i-th optimal finish time:
     *     finish(gi) ≤ finish(oi)
     *
     *   Base: g1 is the globally earliest-finishing activity, so
     *         finish(g1) ≤ finish(o1).
     *
     *   Inductive step: assume finish(gi) ≤ finish(oi).
     *   The next greedy choice gi+1 is the earliest-finishing activity
