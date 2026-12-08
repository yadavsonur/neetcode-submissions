

class Solution {
    private void backtrack(int start, int[] nums, int remain, List<Integer> current, List<List<Integer>> result) {
        if (remain == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < nums.length; i++) {
            // Since nums is sorted, no subsequent elements can fit
            if (nums[i] > remain) {
                break;
            }

            current.add(nums[i]);
            // Pass `i` (not `i + 1`) because the same element can be reused
            backtrack(i, nums, remain - nums[i], current, result);
            current.remove(current.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int maxDepth = nums.length > 0 && nums[0] > 0 ? (target / nums[0]) + 1 : 16;
        backtrack(0, nums, target, new ArrayList<>(maxDepth), result);
        return result;
    }
}
