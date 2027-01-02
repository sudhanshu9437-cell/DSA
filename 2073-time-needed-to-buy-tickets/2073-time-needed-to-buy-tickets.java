class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int n = tickets.length;
        int ans = 0;
        while(tickets[k]!=0){
            for(int i=0; i<n; i++){
                if(tickets[i]==0) continue;
                tickets[i]--;
                ans++;
                if(tickets[k]==0) return ans;
            }
        }
        return ans;
    }
}