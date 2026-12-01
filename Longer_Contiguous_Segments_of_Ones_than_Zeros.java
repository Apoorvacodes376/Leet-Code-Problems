class Solution {
    public boolean checkZeroOnes(String s) {
        int count1 = 0;
        int count0 = 0;
        int max1 = 0;
        int max0 = 0;
        for(char ch: s.toCharArray()){
            if(ch=='1'){
               count1++; 
               count0 = 0;
            }else{
                count0++;
                count1 = 0;
            }
            max1 = Math.max(max1, count1);
            max0 = Math.max(max0, count0);
        }
        return max1>max0;
    }
}
