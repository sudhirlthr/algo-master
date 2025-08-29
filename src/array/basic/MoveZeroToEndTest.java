package array.basic;

import org.junit.jupiter.api.Assertions;

class MoveZeroToEndTest {

    int[][] input = {
            {0,1,0,3,12},
            {0},
            {2,1}
    };
    int[][] output = {
            {1,3,12,0,0},
            {0},
            {2,1}
    };
    MoveZeroToEnd instance = new MoveZeroToEnd();

    @org.junit.jupiter.api.Test
    void moveZeroToEnd() {
        for (int i = 0; i < input.length; i++) {
            instance.moveZeroToEnd(input[i]);
            Assertions.assertArrayEquals(output[i], input[i]);
        }
    }
}