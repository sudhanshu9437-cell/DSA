class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int l = 0, ans = 0, maxF = 0;
        int[] freq = new int[26];
        for(int i=0; i<n; i++){
            freq[s.charAt(i)-'A']++;
            maxF = Math.max(maxF, freq[s.charAt(i)-'A']);
            while((i-l+1)-maxF > k){
                freq[s.charAt(l)-'A']--;
                l++;
            }
            ans = Math.max(ans, i-l+1);
        }
        return ans;
    }
}