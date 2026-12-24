// Problem: https://leetcode.com/problems/subsets/
// Approach: Backtracking. Har element ke liye do choices: include ya exclude.
// Time: O(n * 2^n)
// Space: O(n) extra (result list ke alawa)

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        generate(nums,0,new ArrayList<>(),result);
        return result;

        
    }
    private void generate(
        int [] nums,int index, List<Integer>current, List<List<Integer>> result
    ){
        if(index==nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[index]);
        generate(nums, index+1,current, result);

        current.remove(current.size()-1);
        generate(nums,index+1,current,result);
    }
}
