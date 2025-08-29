package array.hard;

public class FindFIrstPositiveMissingNumber {
    public int firstMissingPositive(int[] nums) {
        if (nums == null || nums.length == 0) return 1;
        int n = nums.length;
        boolean onePresent = false;

        // Step 1: Check if 1 is present
        for (int num : nums) {
            if (num == 1) {
                onePresent = true;
                break;
            }
        }

        // If 1 is not present, the answer is 1
        if (!onePresent) return 1;

        // Step 2: Replace negative numbers and numbers greater than n with 1
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = 1;
            }
        }

        // Step 3: Use index marking to find the first missing positive
        for (int i = 0; i < n; i++) {
            int index = Math.abs(nums[i]) - 1;
            if (index < n && nums[index] > 0) {
                nums[index] = -nums[index];
            }
        }

        // Step 4: Find the first index with a positive value
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }

        // If all indices are marked, return n + 1
        return n + 1;
    }
}
