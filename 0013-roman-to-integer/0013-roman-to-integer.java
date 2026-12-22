class Solution {
    public int romanToInt(String s) {
        int arr[] = {1000, 500, 100, 50, 10, 5, 1};
        char st[] = {'M', 'D', 'C', 'L', 'X', 'V', 'I'};
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<7; i++){
            map.put(st[i], arr[i]);
        }
        int ans = 0;
        for(int j=0; j<s.length(); j++){
            if(j+1<s.length() && map.get(s.charAt(j))<map.get(s.charAt(j+1))){
                ans += map.get(s.charAt(j+1))-map.get(s.charAt(j));
                j++;
            }
            else{
                ans += map.get(s.charAt(j));
            }
        }
        return ans;
    }
}