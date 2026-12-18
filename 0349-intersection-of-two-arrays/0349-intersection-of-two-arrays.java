class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int i = 0;
        int j = 0;
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        HashSet<Integer> set = new HashSet<>();
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]==nums2[j]){
                set.add(nums1[i++]);
                j++;
            }
            else if(nums1[i]>nums2[j]) j++;
            else i++;
        }
        int ans[] = new int[set.size()];
        int x = 0;
        for(int ele : set){
            ans[x++] = ele;
        }
        return ans;
    }
}