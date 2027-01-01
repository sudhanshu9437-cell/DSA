class Pair{
    int temp;
    int idx;
    Pair(int temp, int idx){
        this.temp = temp;
        this.idx = idx;
    }
}
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Pair> st = new Stack<>();
        st.push(new Pair(temperatures[0],0));
        for(int i=1; i<n; i++){
            int temp = temperatures[i];
            while(st.size()>0 && st.peek().temp<temp){
                int idx = st.peek().idx;
                temperatures[idx] = i-idx;
                st.pop();
            }
            st.push(new Pair(temp, i));
        }
        while(st.size()>0){
            int idx = st.peek().idx;
            temperatures[idx] = 0;
            st.pop();
        }
        return temperatures;
    }
}