class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;
        int col = image[sr][sc];
        if(col==color) return image;
        Queue<int[]> q = new LinkedList<>();
        int[][] gir = {{-1,0,0}, {1,0,0}, {0,-1,0}, {0,1,0}};
        image[sr][sc] = color;
        q.add(new int[]{sr, sc, color});
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] g : gir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                int t = f[2]+g[2];
                if(r>=0 && r<m && c>=0 && c<n && image[r][c] == col){
                    q.add(new int[]{r, c, t});
                    image[r][c]=t;
                }
            }
        }
        return image;
    }
}