class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visit = new boolean[n];
        visit[0] = true;
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        while(!q.isEmpty()){
            int f = q.remove();
            for(int ele : rooms.get(f)){
                if(visit[ele]==false){
                    q.add(ele);
                    visit[ele] = true;
                }
            }
        }
        for(boolean flag : visit){
            if(flag==false) return false;
        }
        return true;

    }
}