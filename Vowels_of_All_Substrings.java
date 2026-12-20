class Solution {
    public long countVowels(String word) {
        long sum=0;
        for(int i=0;i<word.length();i++)
        {
            char c=word.charAt(i);
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
            sum+=(long)(i + 1) * (long)(word.length() - i);
        }
        return sum;
    }
}
