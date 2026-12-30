class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        int avg = 0;
        for(int i=0; i<k; i++){
            sum += nums[i];
        }
        avg = sum;
        for(int i=k; i<n; i++){
            sum = sum - nums[i-k] + nums[i];
            avg = Math.max(avg, sum);
        }
        return (double) avg/k;
    }
}