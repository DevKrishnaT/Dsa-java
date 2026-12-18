package Revision;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        List<List<Integer>> list = subsets(nums);
        System.out.println(list);

    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();

        subsetsFormer(list, nums, new ArrayList<>(), 0, nums.length);
        return list;
    }

    public void subsetsFormer(List<List<Integer>> list, int[] nums, List<Integer> subsset, int idx, int n) {
        if (idx == nums.length) {
            list.add(new ArrayList<>(subsset));
            return;
        }

        subsset.add(nums[idx]);
        subsetsFormer(list, nums, subsset, idx + 1, n);
        subsset.remove(subsset.size() - 1);
        subsetsFormer(list, nums, subsset, idx + 1, n);


    }
}
