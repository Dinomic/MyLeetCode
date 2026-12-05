package leetcode.twopointers;

import static leetcode.common.Check.*;

/**
 * 42. Trapping Rain Water (Hard) - https://leetcode.com/problems/trapping-rain-water/
 * <p>
 * Idea: TODO
 * Time O(?), Space O(?).
 */
public class P0042_TrappingRainWater {
//    public int trap(int[] height) {
//        int result = 0;
//        int[] maxL = new int[height.length];
//        maxL[0] = 0;
//        for (int i = 1; i < height.length; i++){
//            maxL[i] = Math.max(height[i-1], maxL[i-1]);
//        }
//
//        int[] maxR = new int[height.length];
//        maxR[height.length - 1] = 0;
//        for (int i = height.length - 2; i >= 0; i--){
//            maxR[i] = Math.max(height[i+1], maxR[i+1]);
//        }
//        for (int i = 0; i < height.length; i++){
//            int temp = Math.min(maxL[i], maxR[i]) - height[i];
//            if (temp > 0) result += temp;
//        }
//        return result;
//    }
    public int trap(int[] height) {
        int result = 0;
        int maxL = 0;
        int maxR = 0;
        int l = 0;
        int r = height.length - 1;
        while (l <= r){
            int temp;
            int minLR = Math.min(maxL, maxR);
            if (maxL < maxR) {
                temp = minLR - height[l];
                if (maxL < height[l]) maxL = height[l];
                l++;
            } else {
                temp = minLR - height[r];
                if (maxR < height[r]) maxR = height[r];
                r--;
            }
            if (temp > 0) result += temp;
        }
        return result;
    }

    public static void main(String[] args) {
        P0042_TrappingRainWater sol = new P0042_TrappingRainWater();
        check(sol.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}), 6);
        check(sol.trap(new int[]{4, 2, 0, 3, 2, 5}), 9);
    }
}
