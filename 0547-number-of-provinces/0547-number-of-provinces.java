class Solution {
    public static void bfs(int i, boolean[] visit, int[][] isConnected){
        Queue<Integer> q = new LinkedList<>();
        int n = isConnected.length;
        q.add(i);
        visit[i] = true;
        while(!q.isEmpty()){
            int f = q.remove();
            for(int j=0; j<n; j++){
                if(isConnected[f][j]==1 && visit[j]==false){
                    q.add(j);
                    visit[j] = true;
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int ans = 0;
        boolean[] visit = new boolean[n];
        for(int i=0; i<n; i++){
            if(!visit[i]){
                bfs(i, visit, isConnected);
                ans++;
            }
        }
        return ans;
    }
}