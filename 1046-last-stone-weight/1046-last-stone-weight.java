class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int ele : stones){
            pq.add(ele);
        }
        while(pq.size()>1){
            int a = pq.remove();
            int b = pq.remove();
            pq.add(a-b);
        }
        return pq.remove();
    }
}