class Solution {
    public void f(int l, int[] arr, ArrayList<Integer> permute,
                  int[] vis, List<List<Integer>> ans) {
        if (l == arr.length) {
            ans.add(new ArrayList<>(permute));
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            if (vis[i] == 1) continue;
            vis[i] = 1;
            permute.add(arr[i]);
            f(l + 1, arr, permute, vis, ans);
            permute.remove(permute.size() - 1);
            vis[i] = 0;
        }
    }
    public List<List<Integer>> permute(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> permute = new ArrayList<>();
        int[] vis = new int[arr.length];
        f(0, arr, permute, vis, ans);
        return ans;
    }
}
