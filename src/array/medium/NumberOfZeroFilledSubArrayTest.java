package array.medium;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumberOfZeroFilledSubArrayTest {

    int[][] inputs = {
            {1, 3, 0, 0, 2, 0, 0, 4},
            {0, 0, 0, 2, 0, 0},
            {2, 10, 2019},
            {0, 0, 0}
    };
    long[] expectedOutputs = {
            6, // 0,0,2,0,0,4
            9, // 0,0,0,2,0,0
            0, // No zeroes
            10 // 0,0,0
    };
    NumberOfZeroFilledSubArray instanceObj = new NumberOfZeroFilledSubArray();

    @Test
    void zeroFilledSubarray() {
        for (int i = 0; i < inputs.length; i++) {
            assertEquals(expectedOutputs[i], instanceObj.zeroFilledSubarray(inputs[i]));
        }
    }
}