class Solution {
    public int islandPerimeter(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int[][] gir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == 1){
                    q.add(new int[]{i, j});
                }
            }
        }
        int ans = 0;
        while(!q.isEmpty()){
            int[] f = q.remove();
            int edg = 0;
            for(int[] g : gir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                if(r>=0 && r<m && c>=0 && c<n && grid[r][c] == 1) edg++;
            }
            ans = ans + 4 - edg;
        }
        return ans;
    }
}