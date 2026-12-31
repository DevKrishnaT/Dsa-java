package Revision.recursionAgain;

import java.util.ArrayList;
import java.util.List;

public class SubsetAgain {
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

    private static void subsetsForm(List<List<Integer>> list, ArrayList<Integer> subsets, int i, int[] nums) {
        list.add(new ArrayList<>(subsets));

        for (int j = i; j < nums.length; j++) {

            subsets.add(nums[j]);
            subsetsForm(list, subsets, j + 1, nums);
            subsets.remove(subsets.size() - 1);
        }

        
    }
}
