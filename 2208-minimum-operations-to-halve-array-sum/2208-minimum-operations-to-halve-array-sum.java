class Solution {
    public int halveArray(int[] nums) {
        PriorityQueue<Double> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int ele : nums){
            pq.add((double)ele);
        }
        double sum = 0;
        for(int ele : nums){
            sum += ele;
        }
        double halve = sum;
        int ans = 0;
        while(halve>sum/2){
            double x = (pq.remove())/2;
            halve -= x;
            pq.add(x);
            ans++;
        }
        return ans;
    }
}