package array.medium;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class NumberOfMatchingSubSequenceTest {

    String[] arr = {
            "abcde",
            "dsahjpjauf",
            "qlhxagxdqh"
    };

    String[][] words = {
            {"a","bb","acd","ace"},
            {"ahjpjau","ja","ahbwzgqnuk","tnmlanowax"},
            {"qlhxagxdq","qlhxagxdq","lhyiftwtut","yfzwraahab"}
    };

    int[] output = {3,2, 2};

    NumberOfMatchingSubSequence instanceObj = new NumberOfMatchingSubSequence();
    @Test
    void numMatchingSubseq() {
        for (int i = 0; i < arr.length; i++) {
            Assertions.assertEquals(output[i], instanceObj.numMatchingSubseq(arr[i], words[i]));
        }
    }

    @Test
    void numMatchingSubseq2() {
        for (int i = 0; i < arr.length; i++) {
            Assertions.assertEquals(output[i], instanceObj.numMatchingSubseq2(arr[i], words[i]));
        }
    }
}