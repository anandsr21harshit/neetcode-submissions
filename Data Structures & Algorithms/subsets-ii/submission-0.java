class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        // sort so that duplicates are next to each other
        Arrays.sort(nums);
        solve(0,nums,subset,result);

        return result;
    }

    void solve(int index,int[] nums,List<Integer> subset,List<List<Integer>> result){
		if(index == nums.length){
            result.add(new ArrayList<>(subset));
            return;
        }
		
        // pick
        subset.add(nums[index]);
        solve(index+1,nums,subset,result);
        
        subset.remove(subset.size()-1);

        // skip duplicates
        // we skip during non-pick
        int next = index+1;
        while(next < nums.length && nums[index] == nums[next]){
            next++;
        }
        solve(next,nums,subset,result);
    }
}
