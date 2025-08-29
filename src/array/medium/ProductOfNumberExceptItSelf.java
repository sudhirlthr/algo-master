package array.medium;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ProductOfNumberExceptItSelf {
    public static void main(String[] args) {
        int[] input = {1, 2, 3, 4};
        int[] result = new ProductOfNumberExceptItSelf().productExceptSelf(input);
        System.out.println(Arrays.toString(result));
    }
    public int[] productExceptSelf(int[] nums) {
        int multiplication = IntStream.of(nums).reduce((a, b) -> a * b).orElse(0);
        for (int i = 0; i < nums.length; i++) {
            nums[i] = multiplication/nums[i];
        }
        return nums;
    }
    public int[] productExceptSelfWithoutDivision(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];
        prefix[0] = 1;
        suffix[nums.length - 1] = 1;
        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }
        for (int i = nums.length-2; i >=0; i++) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }
        for (int i = 0; i < nums.length; i++) {
            nums[i] = prefix[i] * suffix[i];
        }
        return nums;
    }
}
