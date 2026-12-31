package Revision.recursionAgain;

import java.util.ArrayList;
import java.util.List;

public class Permutations {
    static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        List<List<Integer>> list = permute(nums);
        System.out.println(list);
    }

    private static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, new ArrayList<>(), ans);

        return ans;
    }

    private static void backtrack(int[] nums, boolean[] used, List<Integer> current, List<List<Integer>> ans) {

        if (current.size() == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }


            used[i] = true;
            current.add(nums[i]);


            backtrack(nums, used, current, ans);


            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

}
