class Solution {
    public int subarraySum(int[] nums, int k) {
        int[] ps = new int[nums.length];
        ps[0]=nums[0];
        for(int i=1; i<nums.length; i++){
            ps[i]=ps[i-1]+nums[i];
        }
        // ps[l-1] = ps[r]-k 
        //for every current prefixSum check how many times did prefixSum-k appeared
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i = 0; i<ps.length; i++){
            int diff = ps[i]-k;
            if(map.containsKey(diff)){
                count+=map.get(diff);
            }
            map.put(ps[i], map.getOrDefault(ps[i],0)+1);
        }
        return count;
    }
}