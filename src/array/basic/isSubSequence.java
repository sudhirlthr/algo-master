package array.basic;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class isSubSequence {
    public boolean isSubSequence(String s, String t){
        if ((s.length() == 0 && t.length() == 0) || s.length() == 0) return true;
        if (t.length() == 0) return false;

        AtomicInteger s_index = new AtomicInteger(0);
        boolean match = IntStream.range(0, t.length()).anyMatch(t_CharIndex -> {
            if (s_index.get() < s.length() && s.charAt(s_index.get()) == t.charAt(t_CharIndex))
                s_index.getAndIncrement();
            return s_index.get() == s.length();
        });
        return match && s_index.get() == s.length();
    }
    public boolean isSubSequenceOptimized(String s, String t){
        int s_index = 0, t_index = 0;
        while (s_index < s.length() && t_index < t.length()){
            if (s.charAt(s_index) == t.charAt(t_index)) s_index++;
            t_index++;
        }
        return s_index == s.length();
    }
}
