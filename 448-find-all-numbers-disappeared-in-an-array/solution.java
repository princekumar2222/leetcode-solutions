// 4 ms | 66 MB
import java.util.*;

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        boolean[] seen = new boolean[n + 1];
        for (int x : nums) {
            if (x >= 1 && x <= n) seen[x] = true;
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (!seen[i]) ans.add(i);
        }
        return ans;
    }
}