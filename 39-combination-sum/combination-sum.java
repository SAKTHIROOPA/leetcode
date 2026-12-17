class Solution {
    public void f(int i, int target, ArrayList<Integer> temp,
                  ArrayList<List<Integer>> ans, int[] arr) {
        // Base case
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        if (i == arr.length) return;
        // Pick case (same element can be picked again)
        if (arr[i] <= target) {
            temp.add(arr[i]);
            f(i, target - arr[i], temp, ans, arr);
            // Backtracking
            temp.remove(temp.size() - 1);
        }
        // Not pick case
        f(i + 1, target, temp, ans, arr);
    }
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        ArrayList<List<Integer>> ans = new ArrayList<>();
        f(0, target, new ArrayList<>(), ans, arr);
        return ans;
    }
}
