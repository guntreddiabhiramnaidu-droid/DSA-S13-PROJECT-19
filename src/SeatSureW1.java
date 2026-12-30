import java.util.HashSet;

public class SeatSureW1 {

    // Small helper class to return all 3 required values cleanly
    static class BookingStats {
        int repeats;
        int distinct;
        int firstRepeat; // -1 if there are no repeats

        BookingStats(int repeats, int distinct, int firstRepeat) {
            this.repeats = repeats;
            this.distinct = distinct;
            this.firstRepeat = firstRepeat;
        }

        @Override
        public String toString() {
            return "repeats=" + repeats + ", distinct=" + distinct + ", first repeat=" + firstRepeat;
        }
    }

    // 1. Arrays-first version (Count Array) -> Time: O(n + M), Space: O(M) where M is max seat id
    public static BookingStats findDoubleBookingsArray(int[] seatIds) {
        if (seatIds == null || seatIds.length == 0) {
            return new BookingStats(0, 0, -1);
        }

        // Find max seat id to size the count array
        int maxId = seatIds[0];
        for (int id : seatIds) {
            if (id > maxId) {
                maxId = id;
            }
        }

        int[] count = new int[maxId + 1];
        int repeats = 0;
        int distinct = 0;
        int firstRepeat = -1;

        for (int id : seatIds) {
            if (count[id] == 0) {
                distinct++;
            } else {
                repeats++;
                if (firstRepeat == -1) {
                    firstRepeat = id;
                }
            }
            count[id]++;
        }

        return new BookingStats(repeats, distinct, firstRepeat);
    }

    // 2. Collection version (HashSet) -> Time: O(n), Space: O(n)
    // Better when seat IDs are huge/sparse or could cause memory overflow
    public static BookingStats findDoubleBookingsHashSet(int[] seatIds) {
        if (seatIds == null || seatIds.length == 0) {
            return new BookingStats(0, 0, -1);
        }

        HashSet<Integer> seen = new HashSet<>();
        int repeats = 0;
        int firstRepeat = -1;

        for (int id : seatIds) {
            if (!seen.add(id)) {
                repeats++;
                if (firstRepeat == -1) {
                    firstRepeat = id;
                }
            }
        }

        int distinct = seen.size();
        return new BookingStats(repeats, distinct, firstRepeat);
    }

    // Mini LeetCode-style test runner in main()
    public static void main(String[] args) {
        // Worked example from the page
        int[] example = {14, 15, 16, 15, 17, 14};
        String expectedExample = "repeats=2, distinct=4, first repeat=15";

        System.out.println("Worked Example (Array):   " + findDoubleBookingsArray(example)
                + " | Pass: " + findDoubleBookingsArray(example).toString().equals(expectedExample));
        System.out.println("Worked Example (HashSet): " + findDoubleBookingsHashSet(example)
                + " | Pass: " + findDoubleBookingsHashSet(example).toString().equals(expectedExample));

        // Edge cases required by the rubric
        int[] empty = {};
        int[] single = {7};
        int[] allUnique = {1, 2, 3, 4};
        int[] allSame = {5, 5, 5};

        System.out.println("\n--- Edge Cases ---");
        System.out.println("Empty:      " + findDoubleBookingsArray(empty));
        System.out.println("Single:     " + findDoubleBookingsArray(single));
        System.out.println("All unique: " + findDoubleBookingsArray(allUnique));
        System.out.println("All same:   " + findDoubleBookingsArray(allSame));
    }
}