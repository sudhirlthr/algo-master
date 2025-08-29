package array.basic;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FIndUniqueWithinDuplicates {
    public int findUniqueOnGivenArray(List<Integer> list){
        Map<Integer, Long> countOfOccurances = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        return countOfOccurances.entrySet().stream().filter(entry -> entry.getValue() == 1).map(Map.Entry::getKey).findFirst().get();
    }
}
