class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] suf = new int[n];
        pre[0]=1;
        suf[n-1]=1;
        for(int i=1; i<n; i++){
            int j = n-1-i;
            pre[i] = pre[i-1]*nums[i-1];
            suf[j] = suf[j+1]*nums[j+1];
        }
        for(int i=0; i<n; i++){
            nums[i] = pre[i]*suf[i];
        }
        return nums;
    }
}