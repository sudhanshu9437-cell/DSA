class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] lmax = new int[n];
        int[] rmax = new int[n];
        for(int i=0; i<n; i++){
            int j = n-1-i;
            if(i!=0){
                lmax[i] = Math.max(height[i], lmax[i-1]);
                rmax[j] = Math.max(height[j], rmax[j+1]);
            }
            else{
                lmax[i]=height[i];
                rmax[j]=height[j];
            }
        }
        int ans = 0;
        for(int i=0; i<n; i++){
            ans = ans + Math.min(lmax[i], rmax[i])-height[i];
        }
        return ans;
    }
}