package array.basic;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class isSubSequenceTest {

    String[] s_array = {
            "abc",
            "axc"
    };

    String[] t_array = {
            "ahbgdc",
            "ahbgdc"
    };

    boolean[] expected = {true, false};

    isSubSequence instanceObject = new isSubSequence();

    @Test
    void isSubSequence() {
        for (int i = 0; i < s_array.length; i++) {
            Assertions.assertEquals(expected[i], instanceObject.isSubSequence(s_array[i], t_array[i]));
        }
    }

    @Test
    void isSubSequenceOptimized() {
        for (int i = 0; i < s_array.length; i++) {
            Assertions.assertEquals(expected[i], instanceObject.isSubSequence(s_array[i], t_array[i]));
        }
    }
}