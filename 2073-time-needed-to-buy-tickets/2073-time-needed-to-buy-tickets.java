class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int n = tickets.length;
        int ans = tickets[k];
        for(int i=0; i<k; i++){
            ans += Math.min(tickets[k], tickets[i]);
        }
        for(int i=k+1; i<n; i++){
            ans += Math.min(tickets[k]-1, tickets[i]);
        }
        return ans;
    }
}