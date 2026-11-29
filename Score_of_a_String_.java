class Solution {
    public int scoreOfString(String s) {
        int score=0,value1=0,value2=0;
        for(int i=0;i<s.length()-1;i++)
        {
            char c=s.charAt(i);
            char d=s.charAt(i+1);
            value1=c-'0';
            value2=d-'0';
            score+=Math.abs(value1-value2);
        }
        return score;
    }
}
