// Problem: https://leetcode.com/problems/permutations/
// Approach: Backtracking. Har step par ek unused number add karo,
//           recurse karo, phir use hata do.
// Time: O(n^2 * n!)
// Space: O(n) extra (answer list ke alawa)

import java.util.*;

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), ans);
        return ans;
    }

    public void backtrack(int[] nums, List<Integer> temp,
                          List<List<Integer>> ans) {

        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (temp.contains(nums[i]))
                continue;

            temp.add(nums[i]);
            backtrack(nums, temp, ans);
            temp.remove(temp.size() - 1);
        }
    }
}
