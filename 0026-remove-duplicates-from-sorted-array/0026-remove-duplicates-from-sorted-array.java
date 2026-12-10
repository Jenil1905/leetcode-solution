class Solution {
    public int removeDuplicates(int[] nums) {
        int left = 0 , right = 1;
        while(right<nums.length){
            if(nums[right]!=nums[left]){
                left = left+1;
                nums[left]=nums[right];
            }
            right++;
        }
        return left+1;
    }
}