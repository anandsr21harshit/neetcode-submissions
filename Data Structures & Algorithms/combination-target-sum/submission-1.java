class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> combination = new ArrayList<>();
        solve(0,nums,target,combination,result);
        return result;
    }

    void solve(int index,int[]nums,int target,List<Integer> combination, List<List<Integer>> result){
        if(target == 0){
            result.add(new ArrayList<>(combination));
            return;
        }
        if(index == nums.length){
            return;
        }
        
        // pick
        if(target-nums[index] >= 0){
            combination.add(nums[index]);
            solve(index,nums,target-nums[index],combination,result);
            // backtrack
            combination.remove(combination.size()-1);
        }

        // not pick
        solve(index+1,nums,target,combination,result);
    }
}
