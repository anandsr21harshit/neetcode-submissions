class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        recurrPermute(0,nums,result);
        return result;
    }

    void recurrPermute(int index,int[] nums,List<List<Integer>> result){

        if(index == nums.length){
            List<Integer> permute = new ArrayList<>();
            for(int num : nums){
                permute.add(num);
            }
            result.add(permute);
        }

        // try every element at curr pos
        for(int i=index;i<nums.length;i++){
            
            //pick: swap element into curr pos
            // index is curr pos
            swap(index,i,nums);

            // recurse: fix the next position
            recurrPermute(index+1,nums,result);

            // backtrack: restore to original
            swap(index,i,nums);
        }
    }

    void swap(int start,int end,int[] nums){
        int temp = nums[start];
        nums[start] = nums[end];
        nums[end] = temp;
    }
}
