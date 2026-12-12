class Solution {
    public long maxProduct(int[] nums) {
        int l=nums.length;
        for(int i=0;i<l;i++)
        {
            if(nums[i]<0)nums[i]*=-1;
        }
        Arrays.sort(nums);
        long val=100000;
        long ans=(long)nums[l-1]*nums[l-2]*val;
        return ans;
    }
}
