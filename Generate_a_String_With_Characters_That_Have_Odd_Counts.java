class Solution {
    public String generateTheString(int n) {
       String str="";
       for(int i=0;i<n-1;i++)
       {
            str+="a";
       }
       if(n%2==0)
       {
            str+="b";
       }
       else 
       {
            str+="a";
       }
       return str;
    }
}
