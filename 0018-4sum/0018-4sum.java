class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for(int l=0; l<n-3; l++){
            if(l>0 && nums[l]==nums[l-1]) continue;
            for(int i=l+1; i<n-2; i++){
                if(i-l>1 && nums[i]==nums[i-1]) continue;
                int j = i+1;
                int k = n-1;
                while(j<k){
                    long sum = (long) nums[l] + nums[i] + nums[j] + nums[k];
                    if(sum==target){
                        ans.add(Arrays.asList(
                            nums[l], nums[i], nums[j++], nums[k--]
                        ));
                        while(j < k && nums[j] == nums[j-1]) j++;
                        while(j < k && nums[k] == nums[k+1]) k--;
                    }
                    else if(sum<target) j++;
                    else k--;
                }
            }
        }
        return ans;
    }
}