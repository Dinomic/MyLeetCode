package leetcode.strings;

import java.util.HashMap;
import java.util.Map;

import static leetcode.common.Check.*;

/**
 * 290. Word Pattern (Easy) - https://leetcode.com/problems/word-pattern/
 * <p>
 * Idea: TODO
 * Time O(?), Space O(?).
 */
public class P0290_WordPattern {
    public boolean wordPattern(String pattern, String s) {
        Map<Character, String> dict = new HashMap<>();
        for (int i = 0; i < pattern.length() - 1; i++) {
            Character c = pattern.charAt(i);
            int spaceIndex = s.indexOf(' ');
            if (spaceIndex == -1)  return false;
            String subString = s.substring(0, spaceIndex);
            s = s.substring(spaceIndex + 1);
            if (!dict.containsKey(c)) {
                if (dict.containsValue(subString)) return false;
                dict.put(c, subString);
                continue;
            }
            if (!dict.get(c).equals(subString)) return false;
        }
        if (s.contains(" ")) return false;
        Character last = pattern.charAt(pattern.length()-1);
        String lastValue = dict.get(last);
        return (lastValue == null || s.equals(lastValue)) && (lastValue != null || !dict.containsValue(s));
    }

    public static void main(String[] args) {
        P0290_WordPattern sol = new P0290_WordPattern();
        check(sol.wordPattern("abba", "dog cat cat dog"), true);
        check(sol.wordPattern("abba", "dog cat cat fish"), false);
        check(sol.wordPattern("aaaa", "dog cat cat dog"), false);
        check(sol.wordPattern("abba", "dog dog dog dog"), false);
    }
}
