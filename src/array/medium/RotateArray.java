package array.medium;

import java.util.Arrays;
import java.util.stream.IntStream;

public class RotateArray {
    public void rotate(int[] nums, int k){
        int n = nums.length;
        k %= n;
       int[] zeroToKthArray = Arrays.copyOfRange(nums, 0, k+1);
       int[] lastArray = Arrays.copyOfRange(nums, k+1, nums.length);
       nums = IntStream.concat(Arrays.stream(lastArray), Arrays.stream(zeroToKthArray)).toArray();
        System.out.println(Arrays.toString(nums));
    }
}
