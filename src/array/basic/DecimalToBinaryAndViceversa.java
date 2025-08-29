/*
package array.basic;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class DecimalToBinaryAndViceversa {
    public static void main(String[] args) {
        System.out.println(flipBit(9L));
    }

    public static Long flipBit(Long givenNumber){
        String toBinary = convertToBinary(givenNumber);
        System.out.println("given binary: "+toBinary);
        char[] chars = new char[toBinary.length()];
        AtomicInteger index = new AtomicInteger(0);
        toBinary.chars().map(i -> {
            if (i == 0) i =1;
            else if (i == 1) i =0;
            chars[index.get()] = (char) i;
             index.getAndIncrement();
            return i;
        }).collect(Collectors.joining(","));
        System.out.println("converted binary: "+String.valueOf(chars));
        return convertToDecimal(String.valueOf(chars));
    }
    public static String convertToBinary(Long number){
        return Long.toBinaryString(number & 0xffffffffL | 0x100000000L ).substring(1);
    }
    public static Long convertToDecimal(String number){
        return Long.valueOf(number, 2);
    }
}
*/
