class Solution {
    static void helper(int index, int[] nums, List<Integer> lst, int sum, int target, List<List<Integer>> answerList) {
        // Base case 1: Found a valid combination
        if (sum == target) {
            answerList.add(new ArrayList<>(lst));
            return;
        }
        
        // Base case 2: Sum exceeded target or we ran out of numbers
        if (sum > target || index >= nums.length) {
            return;
        }

        // 1. PICK: Include nums[index] and STAY on the same index
        lst.add(nums[index]);
        helper(index, nums, lst, sum + nums[index], target, answerList);
        
        // Backtrack
        lst.remove(lst.size() - 1);

        // 2. NOT PICK: Move to the next number
        helper(index + 1, nums, lst, sum, target, answerList);
    }

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> answerList = new ArrayList<>();
        helper(0, nums, new ArrayList<>(), 0, target, answerList);
        return answerList;
    }
}
