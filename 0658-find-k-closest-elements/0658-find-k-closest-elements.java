class Solution {
    class Triplet implements Comparable<Triplet>{
        int d;
        int y;
        Triplet(int d, int y){
            this.d = d;
            this.y = y;
        }
        public int compareTo(Triplet t){
            if (this.d != t.d) {
            return Integer.compare(t.d, this.d);
        }
        return Integer.compare(t.y, this.y);
        }
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Triplet> pq = new PriorityQueue<>();
        for(int i=0; i<arr.length; i++){
            int y = arr[i];
            int d = Math.abs(x-y);
            pq.add(new Triplet(d, y));
            if(pq.size()>k) pq.remove();
        }
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<k; i++){
            Triplet top = pq.remove();
            ans.add(top.y);
        }
        Collections.sort(ans);
        return ans;
    }
}