class Solution {
    boolean find(int sum, int[] nums)
    {
        for(int i=0;i<nums.length;i++)
        {
            if(sum==nums[i])
            {
                return true;
            }
        }
        return false;
    }
    int seq(int[]nums)
    {
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]!=nums[i-1]+1)
            {
                return i--;
            }
        }
        return nums.length;
    }
    public int missingInteger(int[] nums) {
        int sum=0;
        // Arrays.sort(nums);
        int x=seq(nums);
        for(int i=0;i<x;i++)
        {
            sum+=nums[i];
            // if(!sequence)
            // if(!find(sum,nums))return sum;
        }
        int y=sum;
        while(true)
        {
            if(!find(y++,nums))break;
            // y++;
        }
        return y-1;
    }
}
