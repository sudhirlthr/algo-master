package array.basic;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class RemoveElementInPlaceTest {

    int[][] ip = {
            {0,1,2,2,3,0,4,2},
            {3,2,2,3}
    };
    int[] val = {2,3};
    int[][] op = {
            {0,1,3,0,4,2,2,2},
            {2,2,3,3}
    };
    int[] numberOfUniqueValue = {5,2};

    RemoveElementInPlace obj = new RemoveElementInPlace();


    @Test
    void removeElement() {
        for (int i = 0; i < ip.length; i++) {
            Assertions.assertEquals(numberOfUniqueValue[i], obj.removeElement(ip[i], val[i]));
            Assertions.assertArrayEquals(ip[i], op[i]);
        }
    }
}