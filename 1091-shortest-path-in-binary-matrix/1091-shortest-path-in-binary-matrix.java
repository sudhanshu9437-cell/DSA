class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        Queue<int[]> q = new LinkedList<>();
        boolean[][] visit = new boolean[n][n];
        if(grid[0][0]==0){
            if(n==1) return 1;
            q.add(new int[]{0,0,1});
            visit[0][0] = true;
        }
        int[][] dir = {{1,0,1}, {-1,0,1}, {0,1,1}, {0,-1,1}, {-1,-1,1}, {1,1,1}, {1,-1,1}, {-1,1,1}};
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] d : dir){
                int r = f[0]+d[0];
                int c = f[1]+d[1];
                int t = f[2]+d[2];
                if(r>=0 && r<n && c>=0 && c<n && !visit[r][c] && grid[r][c]==0){
                    if(r==n-1 && c== n-1) return t;
                    q.add(new int[]{r, c, t});
                    visit[r][c] = true;
                }
            }
        }
        return -1;
    }
}