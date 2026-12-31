package Revision.recursionAgain;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        List<List<Integer>> ans = subsets(nums);
        System.out.println(ans);
    }

    private static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();

        subsetsForm(list, new ArrayList<>(), 0, nums);
        return list;
    }

    private static void subsetsForm(List<List<Integer>> list, ArrayList<Integer> subset, int index, int[] nums) {
        if (index >= nums.length) {
            list.add(new ArrayList<>(subset));
            return;
        }


        subset.add(nums[index]);
        subsetsForm(list, subset, index + 1, nums);
        subset.remove(subset.size() - 1);
        subsetsForm(list, subset, index + 1, nums);
    }
}
