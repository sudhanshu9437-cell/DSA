class Pair implements Comparable<Pair>{
    char ch;
    int f;
    Pair(char ch, int f){
        this.ch = ch;
        this.f = f;
    }
    public int compareTo(Pair p){
        if (this.f == p.f) return Character.compare(this.ch, p.ch);
        return Integer.compare(p.f, this.f);
    }
}
class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(char ele : map.keySet()){
            int freq = map.get(ele);
            pq.add(new Pair(ele, freq));
        }
        StringBuilder sb = new StringBuilder();
        while(pq.size()>0){
            Pair top = pq.remove();
            for(int i=0; i<top.f; i++){
                sb.append(top.ch);
            }
        }
        String ans = sb.toString();
        return ans;
    }
}