// 2 ms | 45.1 MB
import java.util.*;

class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        dfs(candidates, target, 0, new ArrayList<>(), ans);
        return ans;
    }

    private void dfs(int[] arr, int remain, int index,
                     List<Integer> path, List<List<Integer>> ans) {

        if (remain == 0) {
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int i = index; i < arr.length; i++) {

            if (arr[i] > remain) continue;

            path.add(arr[i]);

            dfs(arr, remain - arr[i], i, path, ans);

            path.remove(path.size() - 1);
        }
    }
}