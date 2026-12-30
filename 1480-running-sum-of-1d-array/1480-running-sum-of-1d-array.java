class Solution {
    public int[] runningSum(int[] nums) {
        int sum = nums[0];
        for(int i=0; i<nums.length; i++){
            if(i!=0){
                sum = sum+nums[i];
                nums[i] = sum;
            }
            else nums[i] = sum;
        }
        return nums;
    }
}