package leetcode.slidingwindow;

import java.util.HashMap;
import java.util.Map;

import static leetcode.common.Check.*;

/**
 * 424. Longest Repeating Character Replacement (Medium) - https://leetcode.com/problems/longest-repeating-character-replacement/
 * <p>
 * Idea: TODO
 * Time O(?), Space O(?).
 */
public class P0424_LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int r = 0;
        int maxF = 0;
        int max = 0;
        Map<Character, Integer> count = new HashMap<>();
        while(r < s.length()) {
            count.putIfAbsent(s.charAt(r), 0);
            count.put(s.charAt(r), count.get(s.charAt(r)) + 1);
            int c = count.get(s.charAt(r));
            maxF = Math.max(maxF, c);
            while (r-l+1 - maxF > k) {
                count.put(s.charAt(l), count.get(s.charAt(l)) - 1);
                l++;
            }
            max = Math.max(r-l+1, max);
            r++;
        }
        return max;
    }

    public static void main(String[] args) {
        P0424_LongestRepeatingCharacterReplacement sol = new P0424_LongestRepeatingCharacterReplacement();
        check(sol.characterReplacement("ABAB", 2), 4);
        check(sol.characterReplacement("AABABBA", 1), 4);
    }
}
