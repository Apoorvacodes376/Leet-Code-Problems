class Solution {
    public int[] concatWithReverse(int[] nums) {
        int l=nums.length;
        int[] dup=new int[l+l];
        for(int i=0;i<l;i++)
        {
            dup[i]=nums[i];
            dup[l+i]=nums[l-i-1];
        }
        return dup;
    }
}
