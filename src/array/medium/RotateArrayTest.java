package array.medium;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class RotateArrayTest {

    int[][] input ={
            {1,2,3,4,5,6,7},
            {-1,-100,3,99}
    };
    int[] k = {3,2};

    int[][] expected = {
            {5,6,7,1,2,3,4},
            {3,99,-1,-100}
    };

    RotateArray instanceObject = new RotateArray();

    @Test
    void rotate() {
        for (int i = 0; i < input.length; i++) {
            instanceObject.rotate(input[i], k[i]);
            Assertions.assertArrayEquals(expected[i], input[i]);
        }
    }
}