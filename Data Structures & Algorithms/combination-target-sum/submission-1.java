class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> answerList = new ArrayList<>();
        // 1. Sort the array to enable early pruning
        Arrays.sort(candidates); 
        backtrack(0, candidates, target, new ArrayList<>(), answerList);
        return answerList;
    }

    private void backtrack(int startIndex, int[] candidates, int remainingTarget, List<Integer> currentList, List<List<Integer>> answerList) {
        // Base case: exact match found
        if (remainingTarget == 0) {
            answerList.add(new ArrayList<>(currentList));
            return;
        }

        for (int i = startIndex; i < candidates.length; i++) {
            // 2. Early Pruning: Since the array is sorted, no subsequent 
            // numbers can fit either. Stop the loop immediately.
            if (candidates[i] > remainingTarget) {
                break;
            }

            // Pick
            currentList.add(candidates[i]);
            
            // Stay at 'i' (not 'i + 1') to allow reusing the same number
            backtrack(i, candidates, remainingTarget - candidates[i], currentList, answerList);
            
            // Backtrack
            currentList.remove(currentList.size() - 1);
        }
    }
}
