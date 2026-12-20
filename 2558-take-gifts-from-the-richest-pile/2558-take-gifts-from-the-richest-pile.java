class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int ele : gifts){
            pq.add(ele);
        }
        for(int i=0; i<k; i++){
            int top = pq.remove();
            pq.add((int)Math.sqrt(top));
        }
        long ans = 0;
        for(int ele : pq){
            ans += ele;
        }
        return ans;
    }
}