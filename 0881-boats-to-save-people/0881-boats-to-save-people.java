class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int n = people.length;
        Arrays.sort(people);
        int i=0, j=n-1;
        int ans = 0;
        while(i<=j){
            if(people[i]+people[j]<=limit){
                ans++;
                i++;
                j--;
            }
            else if(people[i]<people[j]){
                ans++;
                j--;
            }
            else{
                ans++;
                i++;
            }
        }
        return ans;
    }
}