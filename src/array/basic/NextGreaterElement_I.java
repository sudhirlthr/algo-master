package array.basic;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class NextGreaterElement_I {
    public static void main(String[] args) {
        int[] nums1 = {4, 1, 2};
        int[] nums2 = {1, 3, 4, 2};
        int[] result = new NextGreaterElement_I().nextGreaterElement(nums1, nums2);
        for (int num : result) {
            System.out.print(num + " ");
        }

        int[] result2 = new NextGreaterElement_I().nextGreaterElementOptimized(nums1, nums2);
        for (int num : result2) {
            System.out.print(num + " ");
        }
    }

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = -1;
            int indexOfNums2 = Arrays.stream(nums2).boxed().toList().indexOf(nums1[i]);
            if (indexOfNums2 != -1) {
                for (int j = indexOfNums2 + 1; j < nums2.length; j++) {
                    if (nums2[j] > nums1[i]) {
                        result[i] = nums2[j];
                        break;
                    }
                }
            }
        }
        return result;
    }

    public int[] nextGreaterElementOptimized(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        Stack<Integer> stack = new Stack<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int num: nums2) {
            while(!stack.isEmpty() && num > stack.peek()) {
                map.put(stack.pop(), num);
            }
            stack.push(num);
        }
        for (int i = 0; i < nums1.length; i++) {
            result[i] = map.getOrDefault(nums1[i], -1);
        }
        return result;
    }
}
