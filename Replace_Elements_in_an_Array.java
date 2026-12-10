class Solution {
    int find(int arr[],int x)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(x==arr[i])return i;
        }
        return -1;
    }
    int[] replace(int arr[],int ind,int val)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(ind==i)
            {
                arr[i]=val;
            }
        }
        return arr;
    }
    public int[] arrayChange(int[] nums, int[][] operations) {
        int l=nums.length;
        int o=operations.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<l;i++)
        {
            map.put(nums[i],i);
        }
        for(int i=0;i<o;i++)
        {
            // int ind=find(nums,operations[i][0]);
            // replace(nums,ind,operations[i][1]);
            // nums[ind]=operations[i][1];
            int ind=map.get(operations[i][0]);
            nums[ind]=operations[i][1];
            map.remove(operations[i][0]);
            map.put(operations[i][1], ind);
        }
        return nums;
    }
}
