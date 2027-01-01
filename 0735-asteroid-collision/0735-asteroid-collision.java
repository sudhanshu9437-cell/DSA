class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<n; i++){
            int ast = asteroids[i];
            boolean des = false;
            if(ast>0) st.push(ast);
            else{
                while(st.size()>0 && st.peek()>0){
                    if(st.peek()<Math.abs(ast)) st.pop();
                    else if(st.peek()==Math.abs(ast)){
                        st.pop();
                        des = true;
                        break;
                    }
                    else{
                        des = true;
                        break;
                    }
                }
                if(!des) st.push(ast);
            }
        }
        n = st.size();
        int[] ans = new int[n];
        int j=n-1;
        while(st.size()>0){
            ans[j--] = st.pop();
        }
        return ans;
    }
}