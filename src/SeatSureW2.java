import java.util.HashSet;

public class SeatSureW2 {

    static class Result {
        int repeats;
        int distinct;
        int firstRepeat;
        long ops;

        Result(int repeats, int distinct, int firstRepeat, long ops) {
            this.repeats = repeats;
            this.distinct = distinct;
            this.firstRepeat = firstRepeat;
            this.ops = ops;
        }

        @Override
        public String toString() {
            return "repeats=" + repeats + ", distinct=" + distinct
                    + ", first repeat=" + firstRepeat + " (ops=" + ops + ")";
        }
    }

    static class Solution {
        // Brute-force check against earlier elements -> O(n^2) time, O(1) space
        public Result doubleBookingsBruteForce(int[] seatIds) {
            if (seatIds == null || seatIds.length == 0) {
                return new Result(0, 0, -1, 0);
            }
            long ops = 0;
            int repeats = 0;
            int distinct = 0;
            int firstRepeat = -1;

            for (int i = 0; i < seatIds.length; i++) {
                boolean seenBefore = false;
                for (int j = 0; j < i; j++) {
                    ops++;
                    if (seatIds[j] == seatIds[i]) {
                        seenBefore = true;
                        break;
                    }
                }
                if (seenBefore) {
                    repeats++;
                    if (firstRepeat == -1) {
                        firstRepeat = seatIds[i];
                    }
                } else {
                    distinct++;
                }
            }
            return new Result(repeats, distinct, firstRepeat, ops);
        }

        // Hashing version -> O(n) average time, O(n) space
        public Result doubleBookingsHashSet(int[] seatIds) {
            if (seatIds == null || seatIds.length == 0) {
                return new Result(0, 0, -1, 0);
            }
            long ops = 0;
            HashSet<Integer> seen = new HashSet<>();
            int repeats = 0;
            int firstRepeat = -1;

            for (int id : seatIds) {
                ops++;
                if (!seen.add(id)) {
                    repeats++;
                    if (firstRepeat == -1) {
                        firstRepeat = id;
                    }
                }
            }
            return new Result(repeats, seen.size(), firstRepeat, ops);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] example = {14, 15, 16, 15, 17, 14};

        System.out.println("Brute:   " + sol.doubleBookingsBruteForce(example));
        System.out.println("HashSet: " + sol.doubleBookingsHashSet(example));
    }
}