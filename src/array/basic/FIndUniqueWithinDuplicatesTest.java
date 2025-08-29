package array.basic;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

class FIndUniqueWithinDuplicatesTest {

    FIndUniqueWithinDuplicates obj = new FIndUniqueWithinDuplicates();
    List<List<Integer>> input = Arrays.asList(List.of(1, 2, 3, 4, 3, 2, 1));
    int[] ouput = {4};
    @Test
    void findUniqueOnGivenArray() {
        for (int i = 0; i < input.size(); i++) {
            Assertions.assertEquals(ouput[i], obj.findUniqueOnGivenArray(input.get(i)));
        }
    }
}