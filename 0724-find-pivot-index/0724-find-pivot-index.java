class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int[] lef = new int[n];
        int[] ri = new int[n];
        lef[0]=0;
        ri[n-1] = 0;
        for(int i=n-2; i>=0; i--){
            ri[i] = ri[i+1]+nums[i+1];
        }
        for(int i=0; i<n; i++){
            if(i!=0) lef[i] = lef[i-1]+nums[i-1];
            else lef[i] = 0;
            if(lef[i]==ri[i]) return i;
        }
        return -1;
    }
}