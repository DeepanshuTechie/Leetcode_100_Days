
class Solution {
    public List<List<Integer>> combinationSum(int[] a, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, a, target, new ArrayList<>(), ans);
        return ans;
    }

    void solve(int i, int[] a, int t, List<Integer> list, List<List<Integer>> ans) {
        if (t == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if (i == a.length || t < 0) return;

        list.add(a[i]);
        solve(i, a, t - a[i], list, ans);

        list.remove(list.size() - 1);
        solve(i + 1, a, t, list, ans);
    }
}
