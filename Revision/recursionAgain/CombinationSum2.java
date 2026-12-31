package Revision.recursionAgain;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum2 {
    static void main(String[] args) {
        int[] candidates = new int[]{10, 1, 2, 7, 6, 1, 5};
        int target = 8;
        List<List<Integer>> ans = combinationSum2(candidates, target);
        System.out.println(ans);
    }

    private static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(candidates);

        findCombinations(candidates, target, list, new ArrayList<>(), 0, 0);

        return list;
    }

    private static void findCombinations(int[] candidates, int target, List<List<Integer>> list, ArrayList<Integer> combination, int i, int sum) {
        if (sum == target) {
            list.add(new ArrayList<>(combination));
            return;
        }

        if (sum > target) {
            return;
        }

        for (int j = i; j < candidates.length; j++) {
            if (j > i && candidates[j] == candidates[j - 1]) continue;
            combination.add(candidates[j]);
            findCombinations(candidates, target, list, combination, j + 1, sum += candidates[j]);
            combination.remove(combination.size() - 1);
            sum -= candidates[j];


        }
    }
}
