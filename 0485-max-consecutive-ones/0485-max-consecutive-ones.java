class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max_count = 0;
        int cur_count = 0;
        int n = nums.length;

        for(int j = 0 ;j<n ; j++){
            if(nums[j]==1){
                cur_count++;
            }
            else{
                max_count= Math.max(max_count,cur_count);
                cur_count = 0;
            }
        }
        return Math.max(max_count,cur_count);
    }
}