package array.basic;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;

public class ListExample {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2, 4, 1, 3, 5, 6);
        IntSummaryStatistics summaryStatistics = list.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println((summaryStatistics.getSum()-summaryStatistics.getMax())+" "+(summaryStatistics.getSum()-summaryStatistics.getMin()));

    }
}
