class Pair implements Comparable<Pair>{
    int x;
    int y;
    int sum;
    Pair(int x, int y, int sum){
        this.x = x;
        this.y = y;
        this.sum = sum;
    }
    public int compareTo(Pair p){
        return Integer.compare(this.sum, p.sum);
    }
}
class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        List<List<Integer>> ans = new ArrayList<>();
        if(nums1.length == 0 || nums2.length == 0 || k == 0) {
            return ans;
        }
        int count = Math.min(k, nums1.length);
        for(int i=0; i<count; i++){
            pq.add(new Pair(i, 0, nums1[i]+nums2[0]));
        }
        while(pq.size()>0 && ans.size()<k){
            Pair top = pq.remove();
            int x = top.x;
            int y = top.y;
            ans.add(Arrays.asList(nums1[x], nums2[y]));
            if(y+1<nums2.length) pq.add(new Pair(x, y + 1, nums1[x] + nums2[y + 1]));
        }
        return ans;
    }
}