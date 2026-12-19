
import java.util.*;

class Solution {

    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);

        backtrack(nums, new ArrayList<>(), new boolean[nums.length], ans);

        return ans;
    }

    public void backtrack(int[] nums,
                          List<Integer> temp,
                          boolean[] used,
                          List<List<Integer>> ans) {

        // Base case
        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }

            // Skip duplicate numbers
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }

            // Choose
            temp.add(nums[i]);
            used[i] = true;

            // Recursion
            backtrack(nums, temp, used, ans);

            // Backtracking
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}
