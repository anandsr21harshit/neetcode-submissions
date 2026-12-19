class Solution {
    // using bit-map
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int totalSubset = 1 << n;
        List<List<Integer>> result = new ArrayList<>();

        for(int i=0;i<totalSubset;i++){
            List<Integer> subset = new ArrayList<>();
            // iterate over each element
            // each bit position correspond to nums[j]
            for(int j=0;j<n;j++){
                if((i & (1 << j)) != 0){
                    subset.add(nums[j]);
                }
            }
            result.add(subset);
        }
        return result;
    }

    
}
