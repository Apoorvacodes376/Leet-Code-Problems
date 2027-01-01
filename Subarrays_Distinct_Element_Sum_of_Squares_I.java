class Solution {
    public int sumCounts(List<Integer> nums) {
        int all=0;
        int l=nums.size();
        // int[] arr = nums.toArray(new String[0]);
        // for(int i=0;i<l;i++)
        // {
        //     all+=arr[i];
        // }
        for(int i =0; i< l; i++) {
            int count = 0;
            boolean[] visited = new boolean[101];
            for(int j=i; j< l; j++) {
                int num = nums.get(j);
                if(!visited[num]) {
                    visited[num] = true;
                    count++;
                }
                all += count*count;
            }
        }
        return all;
    }
}
