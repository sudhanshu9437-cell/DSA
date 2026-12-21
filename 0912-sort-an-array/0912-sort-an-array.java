class Solution {
    public void heapify(int[] nums, int n, int i){
        int lar = i;
        int left = 2*i+1;
        int right = 2*i+2;
        if(left<n && nums[left]>nums[lar]){
            lar = left;
        }
        if(right<n && nums[right]>nums[lar]){
            lar = right;
        }
        if(lar != i){
            int temp = nums[i];
            nums[i] = nums[lar];
            nums[lar] = temp;

            heapify(nums, n, lar);
        }
    }
    public int[] sortArray(int[] nums) {
        int n = nums.length;
        for(int i=n/2-1; i>=0; i--){
            heapify(nums, n, i);
        }
        for(int j=n-1; j>=0; j--){
            int temp = nums[0];
            nums[0] = nums[j];
            nums[j] = temp;

            heapify(nums, j, 0);
        }
        return nums;
    }
}