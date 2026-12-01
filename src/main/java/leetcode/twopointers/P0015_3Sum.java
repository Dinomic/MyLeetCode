package leetcode.twopointers;

import java.util.*;
import static leetcode.common.Check.*;

/**
 * 15. 3Sum (Medium) - https://leetcode.com/problems/3sum/
 * <p>
 * Idea: TODO
 * Time O(?), Space O(?).
 */
public class P0015_3Sum {
//    public List<List<Integer>> threeSum(int[] nums) {
//        Set<List<Integer>> result = new HashSet<>();
//        int[] sorted = Arrays.stream(nums).sorted().toArray();
//        for (int i = 0; i < sorted.length; i++) {
//            int l = i + 1;
//            int r = sorted.length - 1;
//            int target = sorted[i];
//            while (l < r) {
//                int sum = sorted[l] + sorted[r];
//                if (sum == -target) {
//                    result.add(List.of(sorted[l], sorted[r], target));
//                }
//                if (sum < -target) {
//                    l++;
//                } else {
//                    r--;
//                }
//            }
//        }
//        return result.stream().toList();
//    }

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int[] sorted = Arrays.stream(nums).sorted().toArray();
        for (int i = 0; i < sorted.length; i++) {
            if (i != 0 && sorted[i] == sorted[i-1]) continue;
            int l = i + 1;
            int r = sorted.length - 1;
            int target = sorted[i];
            while (l < r) {
                int sum = sorted[l] + sorted[r];
                if (sum == -target) {
                    result.add(List.of(sorted[l], sorted[r], target));
                }
                if (sum < -target) {
                    while (sorted[l] == sorted[l+1] && l != sorted.length - 2) l++;
                    l++;
                } else {
                    while (sorted[r] == sorted[r-1] && r != 1) r--;
                    r--;
                }
            }
        }
        return result;
    }


    public static void main(String[] args) {
        P0015_3Sum sol = new P0015_3Sum();
        checkSets(sol.threeSum(new int[]{-100,-70,-60,110,120,130,160}), List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)));
//        checkSets(sol.threeSum(new int[]{0, 1, 1}), List.<List<Integer>>of());
//        checkSets(sol.threeSum(new int[]{0, 0, 0}), List.of(List.of(0, 0, 0)));
    }
}
