class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int[][] gir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        for (int i = 0; i < n; i++) {
            if(grid[0][i]==1){
                q.add(new int[]{0,i});
                grid[0][i]=-1;
            }
            if(grid[m-1][i]==1){
                q.add(new int[]{m-1,i});
                grid[m-1][i]=-1;
            }
        }
        for (int j = 0; j < m; j++){
            if(grid[j][0]==1){
                q.add(new int[]{j,0});
                grid[j][0]=-1;
            }
            if(grid[j][n-1]==1){
                q.add(new int[]{j,n-1});
                grid[j][n-1]=-1;
            }
        }
        int ans = 0;
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] g : gir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                if(r>=0 && r<m && c>=0 && c<n && grid[r][c] == 1) {
                    grid[r][c] = -1;
                    q.add(new int[]{r,c});
                }
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == 1) ans++;
            }
        }
        return ans;
    }
}