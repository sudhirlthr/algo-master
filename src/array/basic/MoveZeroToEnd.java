package array.basic;

import java.util.ArrayList;

public class MoveZeroToEnd {
    /*
    * Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
    Note that you must do this in-place without making a copy of the array.

    Example 1:
    Input: nums = [0,1,0,3,12]
    Output: [1,3,12,0,0]
    Example 2:
    Input: nums = [0]
    Output: [0]
    * */
   public void moveZeroToEnd(int nums[]){
       int[] arr = new ArrayList<Integer>().stream().mapToInt(value -> value).toArray();



       int zeroIndex = 0;
       for (int i = 0; i < nums.length; i++) {
           if (nums[i] != 0 ){
               if( zeroIndex > 0) {
                   int temp = nums[i];
                   nums[i] = 0;
                   nums[i-zeroIndex] = temp;
               }
           } else zeroIndex++;
       }
   }
}
