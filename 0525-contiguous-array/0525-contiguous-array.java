class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int[] ps = new int[n];
        int ans = 0, sum=0;
        for(int i=0; i<n; i++){
            if(nums[i]==0){
                sum--;
                ps[i]=sum;
            }
            else{
                sum++;
                ps[i]=sum;
            }
        }
        HashMap<Integer, Integer> map  = new HashMap<>();
        map.put(0,-1);
        for(int i=0; i<n; i++){
            int ele = ps[i];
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