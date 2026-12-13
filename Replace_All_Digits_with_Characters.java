class Solution {
    char shift(char p,char n)
    {
        return (char)(p+(n-'0'));
    }
    public String replaceDigits(String s) {
        int l=s.length();
        String ans="";
        for(int i=0;i<l;i++)
        {
            char c=s.charAt(i);
            if(i%2==1)
            {
                char d=s.charAt(i-1);
                ans+=shift(d,c);
            }
            else
            {
                ans+=c;
            }
        }
        return ans;
    }
}
