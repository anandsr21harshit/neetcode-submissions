class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> permute = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        recurrPermute(nums,permute,result,used);
        return result;
    }

    void recurrPermute(int[] nums,List<Integer> permute,List<List<Integer>> result,boolean[] used){

        if(permute.size() == nums.length){
            result.add(new ArrayList<>(permute));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(used[i])continue;

            permute.add(nums[i]);
            used[i] = true;
            recurrPermute(nums,permute,result,used);

            permute.remove(permute.size()-1);
            used[i] = false;
        }
    }
}
