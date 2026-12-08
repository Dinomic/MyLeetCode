package leetcode.slidingwindow;

import static leetcode.common.Check.*;

/**
 * 3. Longest Substring Without Repeating Characters (Medium) - https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * <p>
 * Idea: TODO
 * Time O(?), Space O(?).
 */
public class P0003_LongestSubstringWithoutRepeatingCharacters {
//    public int lengthOfLongestSubstring(String s) {
//        if (s.length() == 1) return 1;
//        int max = 0;
//        int r = 1;
//        while (r < s.length()){
//            int t = s.substring(0, r).indexOf(s.charAt(r));
//            if (t != -1){
//                s = s.substring(t+1);
//                r -= t+1;
//            }
//            if (r + 1> max) {
//                max = r + 1;
//            }
//            r++;
//        }
//        return max;
//    }
    public int lengthOfLongestSubstring(String s) {
        if (s.length() == 1) return 1;
        if (s.isEmpty()) return 0;
        String sub = s.substring(0,1);
        int max = 0;
        int r = 1;
        while (r < s.length()){
            int t = sub.indexOf(s.charAt(r));
            if (t != -1){
                sub = sub.substring(t+1);
            }

            sub = sub.concat(String.valueOf(s.charAt(r)));
            if (sub.length() > max) {
                max = sub.length();
            }
            r++;
        }
        return max;
    }

    public static void main(String[] args) {
        P0003_LongestSubstringWithoutRepeatingCharacters sol = new P0003_LongestSubstringWithoutRepeatingCharacters();
        check(sol.lengthOfLongestSubstring("abcabcbb"), 3);
        check(sol.lengthOfLongestSubstring("bbbbb"), 1);
        check(sol.lengthOfLongestSubstring("pwwkew"), 3);
        check(sol.lengthOfLongestSubstring(""), 0);
    }
}
