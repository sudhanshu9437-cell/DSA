class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<List<Integer>> adj = new ArrayList<>();
        int n = graph.length;
        int[] outdegree = new int[n];
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<n; i++){
            outdegree[i] = graph[i].length;
            for(int j : graph[i]){
                adj.get(j).add(i);
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<n; i++){
            if(outdegree[i]==0) q.add(i);
        }
        boolean[] safe = new boolean[n];
        while(!q.isEmpty()){
            int f = q.remove();
            safe[f] = true;
            for(int ele : adj.get(f)){
                outdegree[ele]--;
                if(outdegree[ele]==0) q.add(ele);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(safe[i]) ans.add(i);
        }
        return ans;
    }
}