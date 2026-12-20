class Pair implements Comparable<Pair>{
    int scr;
    int idx;
    Pair(int scr, int idx){
        this.scr = scr;
        this.idx = idx;
    }
    public int compareTo(Pair p){
        return p.scr-this.scr;
    }
}
class Solution {
    public String[] findRelativeRanks(int[] score) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int i=0; i<score.length; i++){
            pq.add(new Pair(score[i], i));
        }
        String[] ans = new String[score.length];
        Pair x = pq.remove();
        ans[x.idx] = "Gold Medal";
        if(pq.size()>0){
            Pair y = pq.remove();
            ans[y.idx] = "Silver Medal";
        }
        if(pq.size()>0){
            Pair z = pq.remove();
            ans[z.idx] = "Bronze Medal";
        }
        int pos = 4;
        while(pq.size()>0){
            Pair top = pq.remove();
            ans[top.idx] = String.valueOf(pos++);
        }
        return ans;
    }
}