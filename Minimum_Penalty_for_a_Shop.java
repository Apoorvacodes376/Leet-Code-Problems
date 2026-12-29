class Solution {
    public int bestClosingTime(String customers) {
        // int l=customers.length();
        // int m=0,mi=10000,y=0,n=0;
        // for(int i=0;i<l;i++){
        //     char c=customers.charAt(i);
        //     if(c=='Y')y++;
        //     if(c=='N')n++;
        //     m=Math.max(m,y);
        //     mi=Math.min(mi,n);
        // }
        // return Math.max(m-l,mi-l);
        int penalty = 0;
        for (int i = 0; i < customers.length(); i++) {
            if (customers.charAt(i) == 'Y') {
                penalty++;
            }
        }
        int minPenalty = penalty;
        int ans = 0;
        for (int i = 0; i < customers.length(); i++) {
            if (customers.charAt(i) == 'Y') {
                penalty--;
            } else {
                penalty++;
            }
            if (penalty < minPenalty) {
                minPenalty = penalty;
                ans = i + 1;
            }
        }
        return ans;
    }
}
