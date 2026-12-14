class Solution {
    public String removeDigit(String number, char digit) {
        int l=number.length();
        String ans="";
        boolean found=false;
        for(int i=0;i<l;i++)
        {
            // char c=number.charAt(i);
            // if(c==digit)
            // {
            //     found=true;
            //     ans+="";
            // }
            // // if(!found)
            // // {
            // //     ans+=c;
            // // }
            // else if(found)
            // {
            //     ans+=c;
            // }
            // else
            // {
            //     ans+=c;
            // }
            // ans+=c;
            if (number.charAt(i) == digit) {
                String temp = number.substring(0, i) 
                            + number.substring(i + 1);

                if (temp.compareTo(ans) > 0) {
                    ans = temp;
                }
            }
        }
        return ans;
    }
}
