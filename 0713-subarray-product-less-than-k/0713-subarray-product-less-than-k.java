class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n = nums.length;
        int left = 0;
        int pro = 1;
        int count = 0;
        for(int right = 0;right < nums.length; right++){
            pro*=nums[right];
        
        while(pro>=k && left<=right){
            pro=pro/nums[left];
            left++;
        }
        count=count + (right-left+1);
    }
        return count;
    }
}