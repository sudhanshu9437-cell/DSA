class Solution {
    public void sortColors(int[] nums) {
        int x0=0, x1=0, x2=0;
        for(int ele : nums){
            if(ele==0) x0++;
            else if(ele==1) x1++;
            else x2++;
        }
        for(int i=0; i<nums.length; i++){
            if(x0>0){
                nums[i]=0;
                x0--;
            }
            else if(x1>0){
                nums[i]=1;
                x1--;
            }
            else if(x2>0){
                nums[i]=2;
                x2--;
            }
        }
    }
}