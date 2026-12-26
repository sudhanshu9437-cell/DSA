class Solution {
    int[][] dir = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };
    public void dfs(int i, int j, boolean[][] visit, int[][] grid, Queue<int[]> q){
        int n = grid.length;
        visit[i][j] = true;
        grid[i][j] = 2;
        for(int[] d : dir){
            int r = i + d[0];
            int c = j + d[1];
            if(r>=0 && r<n && c>=0 && c<n && !visit[r][c] && grid[r][c]==1){
                q.add(new int[] { r, c, 0 });
                dfs(r, c, visit, grid, q);
            }
        }
    }
    public int shortestBridge(int[][] grid) {
        int n = grid.length;
        Queue<int[]> q = new LinkedList<>();
        int[][] dir = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };
        boolean[][] visit = new boolean[n][n];
        boolean found = false;
        for (int i = 0; i < n && !found; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    q.add(new int[] { i, j, 0 });
                    dfs(i, j, visit, grid, q);
                    found = true;
                    break;
                }
            }
        }
        int ans = Integer.MAX_VALUE;
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] g : dir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                int t = f[2]+1;
                if(r>=0 && r<n && c>=0 && c<n && !visit[r][c]){
                    if(grid[r][c]==1) ans = Math.min(ans, f[2]);
                    else{
                        q.add(new int[]{r, c, t});
                        visit[r][c] = true;
                    }
                }
            }
        }
        return ans;

    }
}