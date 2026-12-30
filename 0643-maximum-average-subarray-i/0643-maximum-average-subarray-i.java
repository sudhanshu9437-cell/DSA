class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        double avg = 0.0;
        for(int i=0; i<k; i++){
            sum += nums[i];
        }
        avg = (double)sum/k;
        for(int i=k; i<n; i++){
            sum = sum - nums[i-k] + nums[i];
            avg = Math.max(avg, (double)sum/k);
        }
        return avg;
    }
}