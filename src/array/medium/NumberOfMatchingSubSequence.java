package array.medium;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NumberOfMatchingSubSequence {
    public int numMatchingSubseq(String s, String[] words) {
        int count = 0, index = 0;
        while(index < words.length){
            if (isSubSequence(words[index++], s)) count++;
        }
        return count;
    }
    private boolean isSubSequence(String s, String t){
        int s_index = 0, t_index = 0;
        while (s_index < s.length() && t_index < t.length()){
            if (s.charAt(s_index) == t.charAt(t_index)) s_index++;
            t_index++;
        }
        return s_index == s.length();
    }

    public int numMatchingSubseq2(String s, String[] words) {
        int count = 0;
        Map<String, Long> map = Arrays.stream(words).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        for(String str: map.keySet()){
            int s_index = 0, t_index = 0;
            while (s_index < s.length() && t_index < str.length()){
                if (s.charAt(s_index) == str.charAt(t_index)) t_index++;
                s_index++;
            }
            if (t_index == str.length()) count += map.get(str);
        }
        return count;
    }
}
