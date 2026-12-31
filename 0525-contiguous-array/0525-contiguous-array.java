class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int ans = 0, sum=0;
        for(int i=0; i<n; i++){
            if(nums[i]==0){
                sum--;
                nums[i]=sum;
            }
            else{
                sum++;
                nums[i]=sum;
            }
        }
        HashMap<Integer, Integer> map  = new HashMap<>();
        map.put(0,-1);
        for(int i=0; i<n; i++){
            int ele = nums[i];
            if(map.containsKey(ele)){
                ans = Math.max(ans, i-map.get(ele));
            }
            else{
                map.put(ele, i);
            }
        }
        return ans;
    }
}