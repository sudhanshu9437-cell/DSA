class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans[] = new int[Math.min(nums1.length, nums2.length)];
        for(int ele : nums1){
            map.put(ele, map.getOrDefault(ele, 0)+1);
        }
        int i = 0;
        for(int ele : nums2){
            if(map.containsKey(ele) && map.get(ele)>0){
                ans[i++] = ele;
                map.put(ele, map.get(ele)-1);
            }
        }
        return Arrays.copyOf(ans, i);
    }
}