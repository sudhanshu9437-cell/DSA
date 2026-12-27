class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(n == 1) return Arrays.asList(0);
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] f : edges){
            adj.get(f[0]).add(f[1]);
            adj.get(f[1]).add(f[0]);
        }
        int[] degree = new int[n];
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<n; i++){
            degree[i] = adj.get(i).size();
            if(degree[i]==1) q.add(i);
        }
        boolean[] visit = new boolean[n];
        while(n>2){
            int size = q.size();
            n -= size;
            for(int i=0; i<size; i++){
                int f = q.remove();
                for(int ele : adj.get(f)){
                    degree[ele]--;
                    if(degree[ele]==1) q.add(ele);
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(q.size()>0){
            ans.add(q.remove());
        }
        return ans;
    }
}