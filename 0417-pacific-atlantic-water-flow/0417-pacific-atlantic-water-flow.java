class Solution {
    int[][] dir = {{-1,0}, {1,0}, {0,-1}, {0,1}};
    public void dfs(int i, int j, boolean[][] visit, int[][] heights){
        int m = heights.length;
        int n = heights[0].length;

        visit[i][j] = true;
        for(int[] d : dir){
            int r = i + d[0];
            int c = j + d[1];
            if(r>=0 && r<m && c>=0 && c<n && !visit[r][c] && heights[r][c]>=heights[i][j]){
                dfs(r, c, visit, heights);
            }
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];
        for(int i=0; i<m; i++){
            dfs(i, 0, pacific, heights);
        }
        for(int i=0; i<n; i++){
            dfs(0, i, pacific, heights);
        }
        for(int i=0; i<m; i++){
            dfs(i, n-1, atlantic, heights);
        }
        for(int i=0; i<n; i++){
            dfs(m-1, i, atlantic, heights);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(pacific[i][j]&&atlantic[i][j]){
                    ans.add(Arrays.asList(i,j));
                }
            }
        }
        return ans;
    }
}