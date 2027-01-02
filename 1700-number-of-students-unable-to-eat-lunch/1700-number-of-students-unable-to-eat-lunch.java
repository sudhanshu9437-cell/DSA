class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int n = students.length;
        int s0=0, s1=0;
        for(int ele : students){
            if(ele==0) s0++;
            else s1++;
        }
        for(int ele : sandwiches){
            if(ele==0){
                if(s0>0) s0--;
                else return s1;
            }
            else{
                if(s1>0) s1--;
                else return s0;
            }
        }
        return 0;
    }
}