package array.basic;

import java.util.ArrayList;
import java.util.List;

public class PermutationOfGivenString {
    public static void main(String[] args) {
        String str = "abc";
        System.out.println("Permutations of " + str + ":");
        //permute(str, "");

        permute2("abab");
    }

    public static void permute(String str, String ans) {
        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String ros = str.substring(0, i) + str.substring(i + 1);
            permute(ros, ans + ch);
        }
    }


    private static void permute2(String str){
        List<String> permutations = new ArrayList<>();
        if(str.length() == 0) System.out.print("YES");
        else {
            int n = str.length();
            permuteCheck(str, "", n, permutations);
            for(String ans: permutations){
                if(checkPallindrome(ans)){
                    System.out.println("YES");
                    return;
                }
            }
            System.out.print("NO");
        }
    }

    private static void permuteCheck(String str , String ans, int n, List<String> permutations) {
        if(str.length() == 0 && ans.length() == n) {
            permutations.add(ans);
            return ;
        }
        for(int i=0;i<str.length();i++){
            char c = str.charAt(i);
            String rem = str.substring(0, i) + str.substring(i+1);
            permuteCheck(rem, ans + c, n, permutations);
        }

    }
    private static boolean checkPallindrome(String ans){
        if(ans.length() == 0) return true;
        int index = ans.length()-1;
        for(int i = 0; i < ans.length()/2; i++){
            if(ans.charAt(i) != ans.charAt(index)) return false;
            index--;
        }
        return true;
    }
}
