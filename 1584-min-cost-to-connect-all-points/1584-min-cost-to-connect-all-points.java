class Triplet{
    int node;
    int par;
    int dis;
    Triplet(int node, int par, int dis){
        this.node = node;
        this.par = par;
        this.dis = dis;
    }
}
class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        PriorityQueue<Triplet> pq = new PriorityQueue<>((a, b) -> a.dis - b.dis);
        pq.add(new Triplet(0, -1, 0));
        int sum = 0;
        boolean[] visit = new boolean[n];
        while(!pq.isEmpty()){
            Triplet top = pq.remove();
            int node = top.node, par = top.par, dis = top.dis;
            if(visit[node]==true) continue;
            sum += dis;
            visit[node] = true;
            for(int i=0; i<n; i++){
                if(node==i || i==par) continue;
                if(visit[i]==true) continue;
                int x1 = points[node][0], y1 = points[node][1];
                int x2 = points[i][0], y2 = points[i][1];
                int dist = Math.abs(x1-x2)+Math.abs(y1-y2);
                pq.add(new Triplet(i, node, dist));
            }
        }
        return sum;
    }
}