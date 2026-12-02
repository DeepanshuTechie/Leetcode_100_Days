class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        bt(nums,new ArrayList<>(),0);
        return result;
    }
    void bt(int[] nums,List<Integer> ans,int i){
        if(i == nums.length){
            result.add(new ArrayList<>(ans));
            return ;
        }
        ans.add(nums[i]);
        bt(nums,ans,i+1);
        ans.remove(ans.size()-1);
        bt(nums,ans,i+1);
    }
}