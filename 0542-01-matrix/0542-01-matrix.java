class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        Queue<int[]> q = new LinkedList<>();
        int[][] gir = {{-1,0,1}, {1,0,1}, {0,-1,1}, {0,1,1}};
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(mat[i][j]==0) q.add(new int[]{i, j, 0});
                else mat[i][j] = -1;
            }
        }
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] g : gir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                int t = f[2]+g[2];
                if(r>=0 && r<m && c>=0 && c<n && mat[r][c] == -1){
                    q.add(new int[]{r,c,t});
                    mat[r][c] = t;
                }
            }
        }
        return mat;
    }
}