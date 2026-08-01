public class Q1 {

    static void checkDuplicateSeats(int[] seatNumbers) {

        boolean found = false;
        int[] duplicates = new int[seatNumbers.length];
        int duplicateCount = 0;

        for (int i = 0; i < seatNumbers.length; i++) {

            boolean alreadyReported = false;

            // Check whether this duplicate has already been reported
            for (int k = 0; k < i; k++) {
                if (seatNumbers[i] == seatNumbers[k]) {
                    alreadyReported = true;
                    break;
                }
            }

            if (alreadyReported) {
                continue;
            }

            // Find duplicate
            for (int j = i + 1; j < seatNumbers.length; j++) {
                if (seatNumbers[i] == seatNumbers[j]) {
                    duplicates[duplicateCount] = seatNumbers[i];
                    duplicateCount++;
                    found = true;
                    break;
                }
            }
        }

        if (found) {
            for (int i = 0; i < duplicateCount; i++) {
                System.out.println("Duplicate Seat Number Found: " + duplicates[i]);
            }
        } else {
            System.out.println("No Duplicate Seats Found");
        }
    }

    public static void main(String[] args) {

        int[] seatsWithDuplicate = {101, 102, 103, 102, 105};
        int[] seatsWithoutDuplicate = {101, 102, 103, 104, 105};

        System.out.println("Test Case 1:");
        checkDuplicateSeats(seatsWithDuplicate);

        System.out.println();

        System.out.println("Test Case 2:");
        checkDuplicateSeats(seatsWithoutDuplicate);
    }
}