class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        Queue<int[]> q = new LinkedList<>();
        int[][] dir = {{-1,0,1}, {1,0,1}, {0,-1,1}, {0,1,1}};
        boolean[][] visit = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == 1){
                    q.add(new int[]{i, j, 0});
                    visit[i][j] = true;
                }
            }
        }
        if(q.isEmpty() || q.size()==n*n) return -1;
        int ans = 0;
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] g : dir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                int t = f[2]+g[2];
                if(r>=0 && r<n && c>=0 && c<n && !visit[r][c] && grid[r][c]==0){
                    ans = Math.max(ans, t);
                    q.add(new int[]{r, c, t});
                    visit[r][c] = true;
                }
            }
        }
        return ans;
    }
}