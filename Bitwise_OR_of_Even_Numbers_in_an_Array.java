class Solution {
    int or(int nums[])
    {
        int j=0;
        int ans=0;
        for(int i=0;i<nums.length;i++)
        {
            ans=ans|nums[i];
        }
        return ans;
    }
    public int evenNumberBitwiseORs(int[] nums) {
        int arr[]=new int[nums.length];
        int j=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2==0)
            {
                arr[j++]=nums[i];
            }
        }
        if(j==0)return 0;
        return or(arr);
    }
}
