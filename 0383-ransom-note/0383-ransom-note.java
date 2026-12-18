class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<ransomNote.length(); i++){
            map.put(ransomNote.charAt(i), map.getOrDefault(ransomNote.charAt(i),0)+1);
        }
        for(int i=0; i<magazine.length(); i++){
            if(!map.containsKey(magazine.charAt(i))) continue;
            map.put(magazine.charAt(i), map.getOrDefault(magazine.charAt(i),0)-1);
        }
        for(Integer ele : map.values()){
            if(ele > 0) return false;
        }
        return true;
    }
}