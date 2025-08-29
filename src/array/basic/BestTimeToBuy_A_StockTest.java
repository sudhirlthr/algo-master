package array.basic;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class BestTimeToBuy_A_StockTest {

    int[][] input = {
            {7,1,5,3,6,4},
            {7,6,4,3,1}
    };
    int[] expectedOutput = {5, 0};

    BestTimeToBuy_A_Stock instanceObj = new BestTimeToBuy_A_Stock();

    @Test
    void maxProfit() {
        for (int i = 0; i < input.length; i++) {
            Assertions.assertEquals(expectedOutput[i], instanceObj.maxProfit(input[i]));
        }
    }
}