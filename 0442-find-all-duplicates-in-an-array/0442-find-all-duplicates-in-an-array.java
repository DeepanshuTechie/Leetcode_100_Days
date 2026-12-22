class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> ls = new ArrayList<>();
        for(int m : nums){
            map.put(m,map.getOrDefault(m,0)+1);
        }
        for(int l : nums){
            if(map.get(l) >1){
                ls.add(l);
                map.put(l,1);
            }
        }
        return ls;
    }
}