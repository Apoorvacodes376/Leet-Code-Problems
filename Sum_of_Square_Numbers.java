class Solution {
    public boolean judgeSquareSum(int c) {
        int sum=0;
        double b=0;
        // for(long i=0;i<Math.sqrt(c);i++)
        for(long i=0;i*i<=c;i++)
        {
            // sum+=Math.pow(i,2);
            b=Math.sqrt(c-i*i);
            if(b==(int)b)return true;
            // else return false;
        }
        return false;
    }
}
