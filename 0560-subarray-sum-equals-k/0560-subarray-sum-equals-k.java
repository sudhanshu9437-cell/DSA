class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int[] ps = new int[n];
        int ans = 0;
        ps[0] = nums[0];
        for(int i=1; i<n; i++){
            ps[i] = ps[i-1]+nums[i];
        }
        HashMap<Integer, Integer> map  = new HashMap<>();
        for(int i=0; i<n; i++){
            if(ps[i]==k) ans++;
            int ele = ps[i]-k;
            if(map.containsKey(ele)){
                ans += map.get(ele);
            }
            map.put(ps[i], map.getOrDefault(ps[i],0)+1);
        }
        return ans;
    }
}