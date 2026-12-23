class Solution {
    public static void bfs(int i, int j, char[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int m = grid.length;
        int n = grid[0].length;
        q.add(new int[]{i, j});
        int[][] gir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        grid[i][j] = '0';
        while (!q.isEmpty()) {
            int[] f = q.remove();
            for(int[] g : gir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                if(r>=0 && r<m && c>=0 && c<n && grid[r][c] == '1'){
                    q.add(new int[]{r,c});
                    grid[r][c] = '0';
                }
            }
        }
    }

    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    bfs(i, j, grid);
                    ans++;
                }
            }
        }
        return ans;
    }
}