class Solution {
    void helper(int index, int target, List<Integer> lst, int[] arr, List<List<Integer>> ans){

        //base case 1
        if(target==0){
            List<Integer> ls = new ArrayList<>(lst);
            ans.add(ls);
            return;
        }

        //base case 2
        if(index==arr.length || target<0){
            return;
        }
        

        lst.add(arr[index]);
        helper(index, target-arr[index], lst, arr, ans);
        
        lst.remove(lst.size()-1);
        
        helper(index+1, target, lst, arr, ans);;
        return;

    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(0,target, new ArrayList<>(), nums, ans);
        return ans;
    }
}
