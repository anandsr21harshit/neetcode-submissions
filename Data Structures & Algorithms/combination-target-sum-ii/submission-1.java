class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> combination = new ArrayList<>();
        Arrays.sort(candidates);
        solve(0,candidates,target,combination,result);
        return result;
    }

    void solve(int index,int[] candidates,int target,
    List<Integer> combination,List<List<Integer>> result){

        //base case
        if(target == 0){
            result.add(new ArrayList<>(combination));
            return;
        }
        if(index == candidates.length){
            return;
        }
        //pick
        if(target-candidates[index] >= 0){
            combination.add(candidates[index]);
            solve(index+1,candidates,target-candidates[index],combination,result);

            combination.remove(combination.size()-1);
        }

        // not pick
        // skip duplicate
        int next = index+1;
        while(next < candidates.length && candidates[next] == candidates[index]){
            next++;
        }
        solve(next,candidates,target,combination,result);
    }
}
