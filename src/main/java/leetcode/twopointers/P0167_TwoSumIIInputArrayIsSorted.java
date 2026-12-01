package leetcode.twopointers;

import static leetcode.common.Check.*;

/**
 * 167. Two Sum II - Input Array Is Sorted (Medium) - https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 * <p>
 * Idea: TODO
 * Time O(?), Space O(?).
 */
public class P0167_TwoSumIIInputArrayIsSorted {
//    public int[] twoSum(int[] numbers, int target) {
//        for (int i = 0; i < numbers.length; i++) {
//            for (int j = i + 1; j < numbers.length; j++) {
//                if (numbers[i] + numbers[j] > target) break;
//                if (numbers[i] + numbers[j] == target) {
//                    return new int[]{i + 1, j + 1};
//                }
//            }
//        }
//        return null;
//    }
    public int[] twoSum(int[] numbers, int target) {
        boolean bool = true;
        int i = 0;
        int j = numbers.length - 1;
        while (i < j) {
            int sum = numbers[i] + numbers[j];
            if (sum == target) return new int[]{i + 1, j + 1};
            if (sum < target) {
                i++;
            } else {
                j--;
            }
        };
        return null;
    }

    public static void main(String[] args) {
        P0167_TwoSumIIInputArrayIsSorted sol = new P0167_TwoSumIIInputArrayIsSorted();
        check(sol.twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{1, 2});
        check(sol.twoSum(new int[]{2, 3, 4}, 6), new int[]{1, 3});
        check(sol.twoSum(new int[]{-1, 0}, -1), new int[]{1, 2});
    }
}
