package leetcode.slidingwindow;

import static leetcode.common.Check.*;

/**
 * 567. Permutation in String (Medium) - https://leetcode.com/problems/permutation-in-string/
 * <p>
 * Idea: TODO
 * Time O(?), Space O(?).
 */
public class P0567_PermutationInString {
    public boolean checkInclusion(String s1, String s2) {
        int l = 0;
        int r = 0;
        String s1sub = "";
        while (r < s2.length()){
            String rChar = String.valueOf(s2.charAt(r));
            if (s1.contains(rChar)){
                s1 = s1.replaceFirst(rChar,"");
                s1sub = s1sub.concat(rChar);
                r++;
            } else {
                String lChar = String.valueOf(s2.charAt(l));
                if (s1sub.contains(lChar)){
                    s1sub = s1sub.replaceFirst(lChar,"");
                    s1 = s1.concat(lChar);
                }
                l++;
                r = Math.max(l, r);
            }
            if (s1.isEmpty()) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        P0567_PermutationInString sol = new P0567_PermutationInString();
        check(sol.checkInclusion("ab", "eidbaooo"), true);
//        check(sol.checkInclusion("ab", "eidboaoo"), false);
//        check(sol.checkInclusion("adc", "dcda"), true);
    }
}
