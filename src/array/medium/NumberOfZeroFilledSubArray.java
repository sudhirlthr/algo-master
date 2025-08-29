package array.medium;

public class NumberOfZeroFilledSubArray {
    public long zeroFilledSubarray(int[] nums) {
        int count = 0;
        int zeros = 0;
        for (int num: nums){
            if (num == 0) zeros++;
            else {
                count += zeros * (zeros + 1) / 2; // Sum of first n natural numbers formula: n * (n + 1) / 2
                zeros = 0; // Reset zeros count
            }
        }
        count += zeros * (zeros + 1) / 2; // Add remaining zeros if any
        return count;
    }
}
