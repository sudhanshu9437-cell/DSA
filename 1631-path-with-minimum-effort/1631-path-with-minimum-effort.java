class Pair {
    int r;
    int c;
    int d;
    Pair(int r, int c, int d) {
        this.r = r;
        this.c = c;
        this.d = d;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        int row = heights.length;
        int col = heights[0].length;
        int[][] dist = new int[row][col];
        for(int i=0; i<row; i++){
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        dist[0][0] = 0;
        int[][] dir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.d, b.d));
        pq.add(new Pair(0, 0, 0));
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            for(int[] di : dir){
                int u = curr.r + di[0];
                int v = curr.c + di[1];
                if(u>=0 && u<row && v>=0 && v<col){
                    int eff = Math.max(curr.d, Math.abs(heights[u][v]-heights[curr.r][curr.c]));
                    if(dist[u][v]>eff){
                        pq.add(new Pair(u, v, eff));
                        dist[u][v] = eff;
                    }
                }
            }
        }
        return dist[row-1][col-1];
    }
}