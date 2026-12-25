class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;
        int col = image[sr][sc];
        if(col==color) return image;
        Queue<int[]> q = new LinkedList<>();
        int[][] gir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        image[sr][sc] = color;
        q.add(new int[]{sr, sc});
        while(!q.isEmpty()){
            int[] f = q.remove();
            for(int[] g : gir){
                int r = f[0]+g[0];
                int c = f[1]+g[1];
                if(r>=0 && r<m && c>=0 && c<n && image[r][c] == col){
                    q.add(new int[]{r, c});
                    image[r][c]=color;
                }
            }
        }
        return image;
    }
}