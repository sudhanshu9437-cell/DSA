class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int[][] gir = {{-1,0,1}, {1,0,1}, {0,-1,1}, {0,1,1}};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == 2){
                    q.add(new int[]{i, j, 0});
                }
            }
        }
        int ans = 0;
        while(!q.isEmpty()){
            int[] f = q.remove();
            ans = Math.max(ans, f[2]);
            for(int[] g : gir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                int t = f[2]+g[2];
                if(r>=0 && r<m && c>=0 && c<n && grid[r][c] == 1){
                    q.add(new int[]{r,c,t});
                    grid[r][c] = 2;
                }
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == 1) return -1;
            }
        }
        return ans;
    }
}