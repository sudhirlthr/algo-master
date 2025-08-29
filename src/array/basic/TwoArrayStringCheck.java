package array.basic;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class TwoArrayStringCheck {
    public static void main(String[] args) {
        String input[] = {"ab", "ab", "abc"};
        String query[] = {"ab", "abc", "bc"};
        int[] result = new int[input.length];
        AtomicInteger index = new AtomicInteger(0);
        List<String> stringList = Arrays.stream(query).filter(str -> {
            int frequency = Collections.frequency(Arrays.stream(input).collect(Collectors.toList()), str);
            result[index.get()] = frequency;
            index.set(index.get() + 1);
            return true;
        }).toList();
        stringList.forEach(System.out::println);
        Arrays.stream(result).forEach(System.out::println);
    }
}
