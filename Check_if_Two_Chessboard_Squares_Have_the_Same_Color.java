class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        // if((coordinate1-'0')%2==0 && (coordinate2-'0'%2==0))return true;
        // boolean b=false,w=false;
        // char a1=coordinate1.charAt(0);
        // char n1=coordinate1.charAt(1);
        // char a2=coordinate2.charAt(0);
        // char n2=coordinate2.charAt(1);
        // if((a1-'0')%2==0 &&(a2-'0')%2==0)
        // {
        //     if((n1-'0')%2==0 &&(n2-'0')%2==0)
        //     return true;
        // }
        // return false;
        int c1 = (coordinate1.charAt(0) - 'a') + (coordinate1.charAt(1) - '0');
        int c2 = (coordinate2.charAt(0) - 'a') + (coordinate2.charAt(1) - '0');
        return c1 % 2 == c2 % 2;
    }
}
