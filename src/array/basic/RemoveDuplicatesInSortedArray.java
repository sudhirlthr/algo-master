package array.basic;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class RemoveDuplicatesInSortedArray {
    public static void main(String[] args) {
        //int[] arr = {0,0,1,1,1,2,2,3,3,4};
        int[] arr = {1,1,2,2,3,3,4};
        System.out.println(new RemoveDuplicatesInSortedArray().getNumberOfUniqueElementsWithArray(arr));
        System.out.println(Arrays.toString(arr));
        //System.out.println(new RemoveDuplicatesInSortedArray().getNumberOfUniqueElementsWithArray2(arr));
        //System.out.println(Arrays.toString(arr));
    }
    public int getNumberOfUniqueElements(int[] arr){
        return (int) Arrays.stream(arr).distinct().count();
    }

    public int getNumberOfUniqueElementsWithArray(int[] arr){
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != arr[index]){
                index++;
                arr[index] = arr[i];
            }
        }
        return index+1;
    }
    public int getNumberOfUniqueElementsWithArray2(int[] arr){
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arr).forEach(value -> {
            if (value != arr[index.get()]){
                index.getAndIncrement();
                arr[index.get()] = value;
            }
        });
        return index.getAndIncrement()+1;
    }
}
