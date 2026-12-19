class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        recursiveSolve(0,nums,subset,result);
        return result;
    }

    void recursiveSolve(int index,int[] nums, List<Integer> subset,List<List<Integer>> res){
        if(index == nums.length){
            res.add(new ArrayList<>(subset));
            return;
        }
        // pick
        subset.add(nums[index]);
        recursiveSolve(index+1,nums,subset,res);

        // backtrack
        subset.remove(subset.size()-1);
        recursiveSolve(index+1,nums,subset,res);
    }
}
