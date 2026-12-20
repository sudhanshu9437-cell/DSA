class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        HashMap<Integer, Integer> map = new HashMap<>();
        HashMap<Integer, Integer> maps = new HashMap<>();
        int n = nums1.length;
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                int sum = nums1[i]+nums2[j];
                int sums = -1*(nums3[i]+nums4[j]);
                map.put(sum, map.getOrDefault(sum, 0)+1);
                maps.put(sums, maps.getOrDefault(sums, 0)+1);
            }
        }
        int ans = 0;
        for(int ele : map.keySet()){
            if(maps.containsKey(ele)){
                ans += map.get(ele)*maps.get(ele);
            }
        }
        return ans;
    }
}