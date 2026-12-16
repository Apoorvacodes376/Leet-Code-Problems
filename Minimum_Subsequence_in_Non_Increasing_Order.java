class Solution {
    // // int sum(int a,int b, int[]arr)
    // {
    //     int sum=0;
    //     for(int i=0;i<arr.length;i++)
    //     {
    //         sum+=arr[i];
    //     }
    //     return sum-a-b;
    // }
    public List<Integer> minSubsequence(int[] nums) {
        Arrays.sort(nums);
        int sum=0,total=0;
        // int ans[]=new int[2];
        List<Integer> ans = new ArrayList<>();
        for (int x : nums) {
            total += x;
        }
        for(int i=nums.length-1;i>=0;i--)
        {
            // if(nums[i]+nums[i+1]>=sum(nums[i],nums[i+1],nums))
            // {
                // return [nums[i],nums[i+1]];
                // ans[0]=nums[i];
                // ans[1]=nums[i+1];
                 sum += nums[i];
                ans.add(nums[i]);
                total-=nums[i];
                 if (sum > total) {
                break;
            // }
            }
        }
        return ans;
    }
}
