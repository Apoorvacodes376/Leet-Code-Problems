class Solution {
    public int[] decompressRLElist(int[] nums) {
        int l=nums.length;
        int j=0;
        ArrayList<Integer> da = new ArrayList<>();
        int x=0;
        for(int i=0;i<l;i++)
        {
            if(i%2==0)
            {
                x=nums[i];
            }
            else
            {
                while(x!=0)
                {
                    da.add(nums[i]);
                    // arr[j++]=dynamicArray.get(i);
                    // arr[j++]=nums[i];
                    x--;
                }
            }
        }
        int arr[]=new int[da.size()];
        for(int i=0;i<da.size();i++)
        {
            arr[i]=da.get(i);
        }
        // return dynamicArray.toArray();
        return arr;
    }
}
