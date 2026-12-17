class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0 , right = 0 , zeros = 0;
        int maxLen = Integer.MIN_VALUE;
        while(right<nums.length){
            if(nums[right]==0){
                zeros++;
            }
            right++;
            if(zeros>k){
                while(zeros>k){
                    if(nums[left]==0){
                        zeros--;
                    }
                    left++;
                }
            }
            if(right-left>maxLen) maxLen = right-left;
        }
        return maxLen;
    }
}