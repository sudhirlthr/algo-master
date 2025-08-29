package array.basic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestCommonPrefixTest {

    @Test
    void longestCommonPrefix() {
        LongestCommonPrefix instanceObj = new LongestCommonPrefix();
        String[] input1 = {"flower", "flow", "flight"};
        String[] input2 = {"dog", "racecar", "car"};
        String[] input3 = {"a", "b", "c"};
        String[] input4 = {"ab", "a"};

        assertEquals("fl", instanceObj.longestCommonPrefix(input1));
        assertEquals("", instanceObj.longestCommonPrefix(input2));
        assertEquals("", instanceObj.longestCommonPrefix(input3));
        assertEquals("a", instanceObj.longestCommonPrefix(input4));
    }
}