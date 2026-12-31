package Revision.recursionAgain;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
    static void main(String[] args) {
        int[] candidates = new int[]{2, 3, 6, 7};
        int target = 7;
        List<List<Integer>> ans = combinationSum(candidates, target);
        System.out.println(ans);
    }

    private static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> list = new ArrayList<>();

        findCombinations(candidates, target, list, new ArrayList<>(), 0, 0);

        return list;
    }

    private static void findCombinations(int[] candidates, int target, List<List<Integer>> list, ArrayList<Integer> combinations, int index, int sum) {
        if (sum == target) {
            if (!list.contains(combinations)) {
                list.add(new ArrayList<>(combinations));
            }
            return;
        }

        if (sum > target || index > candidates.length) {
            return;
        }


        for (int i = index; i < candidates.length; i++) {
            combinations.add(candidates[i]);
            findCombinations(candidates, target, list, combinations, i, sum + candidates[i]);
            combinations.remove(combinations.size() - 1);
            findCombinations(candidates, target, list, combinations, i + 1, sum);
        }
    }
}
