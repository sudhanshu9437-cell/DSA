class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int i = 0;
        for(int ele : nums){
            if(map.containsKey(ele)){
                int x = map.get(ele);
                if(Math.abs(x-i)<=k) return true;
            }
            map.put(ele, i++);
        }
        return false;
    }
}